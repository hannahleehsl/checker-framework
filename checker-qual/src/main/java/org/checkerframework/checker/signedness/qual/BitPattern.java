package org.checkerframework.checker.signedness.qual;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.SubtypeOf;

/**
 * The value is not an arithmetic quantity, but is manipulated as a pattern of bits. Examples include
 * the return value of {@code Double.doubleToLongBits} and values used as bitsets.
 *
 * <p>All bitwise operators ({@code &}, {@code |}, {@code ^}, {@code ~}) and shifts ({@code <<},
 * {@code >>}, {@code >>>}) are permitted on values annotated with {@code @BitPattern}. All
 * arithmetic operators ({@code +}, {@code -}, {@code *}, {@code /}, {@code %}) and string
 * concatenation are forbidden.
 *
 * @checker_framework.manual #signedness-checker Signedness Checker
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@SubtypeOf({UnknownSignedness.class})
public @interface BitPattern {}

