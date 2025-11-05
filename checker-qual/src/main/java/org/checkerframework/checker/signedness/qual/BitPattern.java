package org.checkerframework.checker.signedness.qual;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.SubtypeOf;

/**
 * The value is not an arithmetic quantity but rather a bit pattern that is manipulated using
 * bitwise operations. Examples include the return value of {@code Double.doubleToLongBits} and
 * values used as bitsets.
 *
 * <p>All bitwise operators and shifts are permitted on {@code @BitPattern} values. All arithmetic
 * operators are forbidden.
 *
 * @checker_framework.manual #signedness-checker Signedness Checker
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@SubtypeOf({UnknownSignedness.class})
public @interface BitPattern {}
