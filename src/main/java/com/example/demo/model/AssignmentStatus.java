package com.example.demo.model;

//public enum AssignmentStatus {
//    PENDING,
//    ACCEPTED,
//    REJECTED,
//    COMPLETED,
//    CANCELLED
//}


public enum AssignmentStatus {
    PENDING,
    ACCEPTED,
    IN_PROGRESS,  // after check-in
    WORK_DONE,    // after check-out
    COMPLETED,
    REJECTED,
    CANCELLED
}
