package com.drivingtest.portal.enums;

/** Portal user roles controlling access level. */
public enum UserRole {
    STUDENT,
    INSTRUCTOR,
    ADMIN,
    /** Writes blog posts and submits them for approval; no other elevated access. */
    SEO
}
