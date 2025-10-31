package okhttp3.internal.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.e0;
import mt.r;
import mt.s;
import mt.t;
import mt.v;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileSystem.kt */
@Metadata
/* loaded from: classes2.dex */
public interface FileSystem {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final FileSystem f26554a;

    /* compiled from: FileSystem.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f26555a = 0;

        /* compiled from: FileSystem.kt */
        @Metadata
        /* loaded from: classes2.dex */
        public static final class SystemFileSystem implements FileSystem {
            @Override // okhttp3.internal.io.FileSystem
            @NotNull
            public final r a(@NotNull File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                Logger logger = t.f23763a;
                Intrinsics.checkNotNullParameter(file, "<this>");
                return new r(new FileInputStream(file), e0.f23736d);
            }

            @Override // okhttp3.internal.io.FileSystem
            @NotNull
            public final v b(@NotNull File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                try {
                    Logger logger = t.f23763a;
                    Intrinsics.checkNotNullParameter(file, "<this>");
                    return s.e(new FileOutputStream(file, false));
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    Logger logger2 = t.f23763a;
                    Intrinsics.checkNotNullParameter(file, "<this>");
                    return s.e(new FileOutputStream(file, false));
                }
            }

            @Override // okhttp3.internal.io.FileSystem
            public final void c(@NotNull File directory) {
                Intrinsics.checkNotNullParameter(directory, "directory");
                File[] listFiles = directory.listFiles();
                if (listFiles != null) {
                    int length = listFiles.length;
                    int i10 = 0;
                    while (i10 < length) {
                        File file = listFiles[i10];
                        i10++;
                        if (file.isDirectory()) {
                            Intrinsics.checkNotNullExpressionValue(file, "file");
                            c(file);
                        }
                        if (!file.delete()) {
                            throw new IOException(Intrinsics.i(file, "failed to delete "));
                        }
                    }
                    return;
                }
                throw new IOException(Intrinsics.i(directory, "not a readable directory: "));
            }

            @Override // okhttp3.internal.io.FileSystem
            public final boolean d(@NotNull File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                return file.exists();
            }

            @Override // okhttp3.internal.io.FileSystem
            public final void e(@NotNull File from, @NotNull File to2) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to2, "to");
                f(to2);
                if (from.renameTo(to2)) {
                    return;
                }
                throw new IOException("failed to rename " + from + " to " + to2);
            }

            @Override // okhttp3.internal.io.FileSystem
            public final void f(@NotNull File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                if (!file.delete() && file.exists()) {
                    throw new IOException(Intrinsics.i(file, "failed to delete "));
                }
            }

            @Override // okhttp3.internal.io.FileSystem
            @NotNull
            public final v g(@NotNull File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                try {
                    Logger logger = t.f23763a;
                    Intrinsics.checkNotNullParameter(file, "<this>");
                    return s.e(new FileOutputStream(file, true));
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    Logger logger2 = t.f23763a;
                    Intrinsics.checkNotNullParameter(file, "<this>");
                    return s.e(new FileOutputStream(file, true));
                }
            }

            @Override // okhttp3.internal.io.FileSystem
            public final long h(@NotNull File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                return file.length();
            }

            @NotNull
            public final String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        static {
            new Companion();
        }

        private Companion() {
        }
    }

    static {
        int i10 = Companion.f26555a;
        f26554a = new Companion.SystemFileSystem();
    }

    @NotNull
    r a(@NotNull File file);

    @NotNull
    v b(@NotNull File file);

    void c(@NotNull File file);

    boolean d(@NotNull File file);

    void e(@NotNull File file, @NotNull File file2);

    void f(@NotNull File file);

    @NotNull
    v g(@NotNull File file);

    long h(@NotNull File file);
}
