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
 * @bug 8397394
 * @summary Verify dangling doc comments are handled properly
 * @library /tools/lib /tools/javac/lib
 * @modules jdk.compiler/com.sun.tools.javac.api
 *          jdk.compiler/com.sun.tools.javac.main
 *          jdk.compiler/com.sun.tools.javac.util
 * @compile LocalStaticDeclarations3.java
 * @build toolbox.ToolBox
 * @run junit LocalStaticDeclarations3
 */

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import toolbox.JavacTask;
import toolbox.JUnitTestBase;
import toolbox.Task;

import static org.junit.jupiter.api.Assertions.*;

public class LocalStaticDeclarations3 extends JUnitTestBase {
    @Test
    public void testLocalStatic() throws IOException {
        Path classes = base().resolve("classes");

        Files.createDirectories(classes);

        List<String> expected = List.of(
            "Test.java:3:22: compiler.err.mod.not.allowed.here: static",
            "1 error"
        );

        List<String> out;

        out =
            new JavacTask(tb())
                    .sources("""
                             public class Test {
                                 public void test() {
                                     final static class C {}
                                 }
                             }
                             """)
                    .options("-XDrawDiagnostics")
                    .outdir(classes)
                    .run(Task.Expect.FAIL)
                    .writeAll()
                    .getOutputLines(Task.OutputKind.DIRECT);

        assertEquals(expected, out);

        out =
            new JavacTask(tb())
                    .sources("""
                             public class Test {
                                 public void test() {
                                           static class C {}
                                 }
                             }
                             """)
                    .options("-XDrawDiagnostics")
                    .outdir(classes)
                    .run(Task.Expect.FAIL)
                    .writeAll()
                    .getOutputLines(Task.OutputKind.DIRECT);

        assertEquals(expected, out);
    }
}
