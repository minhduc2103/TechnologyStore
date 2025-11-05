package com.example.technologystore.ViewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.technologystore.Model.UserModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class AuthViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance()
    private val myRef = database.getReference("Users")

    private val _registerStatus = MutableLiveData<Boolean>()
    val registerStatus: LiveData<Boolean> = _registerStatus

    private val _loginStatus = MutableLiveData<Boolean>()
    val loginStatus: LiveData<Boolean> = _loginStatus

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> = _errorMessage

    fun register(email: String, password: String, name: String) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {

                    myRef.addListenerForSingleValueEvent(object : ValueEventListener {
                        override fun onDataChange(snapshot: DataSnapshot) {
                            val nextId = snapshot.childrenCount.toInt() + 1

                            val user = UserModel(
                                id = nextId,
                                name = name,
                                email = email,
                                password = password
                            )

                            myRef.child(nextId.toString()).setValue(user)
                                .addOnSuccessListener {
                                    _registerStatus.postValue(true)
                                    Log.d("Auth", "User created with ID: $nextId")
                                }
                                .addOnFailureListener { error ->
                                    _errorMessage.postValue(error.message)
                                }
                        }

                        override fun onCancelled(error: DatabaseError) {
                            _errorMessage.postValue(error.message)
                        }
                    })

                } else {
                    _errorMessage.postValue(task.exception?.message)
                    Log.e("Auth", "Register failed: ${task.exception?.message}")
                }
            }
    }

    fun login(email: String, password: String) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val user = auth.currentUser
                    if (user != null) {
                        Log.d("Auth", "Login success: ${user.email}")
                        _loginStatus.postValue(true)
                    } else {
                        _errorMessage.postValue("Không thể lấy thông tin người dùng.")
                    }
                } else {
                    _errorMessage.postValue(task.exception?.message)
                    Log.e("Auth", "Login failed: ${task.exception?.message}")
                }
            }
    }
}
