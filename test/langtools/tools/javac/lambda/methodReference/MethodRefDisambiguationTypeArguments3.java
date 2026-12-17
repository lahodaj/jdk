/*
 * Copyright (c) 2026, Oracle and/or its affiliates. All rights reserved.
 * DO NOT ALTER OR REMOVE COPYRIGHT NOTICES OR THIS FILE HEADER.
 *
 * This code is free software; you can redistribute it and/or modify it
 * under the terms of the GNU General Public License version 2 only, as
 * published by the Free Software Foundation.
 *
 * This code is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or
 * FITNESS FOR A PARTICULAR PURPOSE.  See the GNU General Public License
 * version 2 for more details (a copy is included in the LICENSE file that
 * accompanied this code).
 *
 * You should have received a copy of the GNU General Public License version
 * 2 along with this work; if not, write to the Free Software Foundation,
 * Inc., 51 Franklin St, Fifth Floor, Boston, MA 02110-1301 USA.
 *
 * Please contact Oracle, 500 Oracle Parkway, Redwood Shores, CA 94065 USA
 * or visit www.oracle.com if you need additional information or have any
 * questions.
 */

/**
 * @test
 * @bug 8399801
 * @summary Verify type arguments of method references are reflected correctly
 *          when evaluating overloads.
 * @compile MethodRefDisambiguationTypeArguments3.java
 * @run main MethodRefDisambiguationTypeArguments3
 */
class MethodRefDisambiguationTypeArguments3 {
    static int called;
    <T, U> void m(String s) {
        called = 0;
    }

    static <T> void m(Integer x) {
        called = 1;
    }

    <T> void m(String s, Integer... x) {
        called = 2;
    }

    void use(Action a) {
        a.run("");
    }

    interface Action {
        void run(String x);
    }
    void main() {
        use(this::<String>m);
        if (called != 2) {
            throw new AssertionError("Wrong method called: " + called);
        }
    }
}