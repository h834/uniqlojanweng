package js;

import com.google.android.gms.common.api.a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.io.AccessDeniedException;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import zr.p0;

/* compiled from: FileTreeWalk.kt */
@Metadata
/* loaded from: classes2.dex */
public final class c implements Sequence<File> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final File f20534a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final FileWalkDirection f20535b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1<File, Boolean> f20536c;

    /* renamed from: d, reason: collision with root package name */
    public final Function1<File, Unit> f20537d;

    /* renamed from: e, reason: collision with root package name */
    public final Function2<File, IOException, Unit> f20538e;

    /* renamed from: f, reason: collision with root package name */
    public final int f20539f;

    /* compiled from: FileTreeWalk.kt */
    /* loaded from: classes2.dex */
    public static abstract class a extends AbstractC0267c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull File rootDir) {
            super(rootDir);
            Intrinsics.checkNotNullParameter(rootDir, "rootDir");
        }
    }

    /* compiled from: FileTreeWalk.kt */
    /* loaded from: classes2.dex */
    public final class b extends zr.b<File> {

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final ArrayDeque<AbstractC0267c> f20540c;

        /* compiled from: FileTreeWalk.kt */
        /* loaded from: classes2.dex */
        public final class a extends a {

            /* renamed from: b, reason: collision with root package name */
            public boolean f20542b;

            /* renamed from: c, reason: collision with root package name */
            public File[] f20543c;

            /* renamed from: d, reason: collision with root package name */
            public int f20544d;

            /* renamed from: e, reason: collision with root package name */
            public boolean f20545e;

            /* renamed from: f, reason: collision with root package name */
            public final /* synthetic */ b f20546f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull b bVar, File rootDir) {
                super(rootDir);
                Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                this.f20546f = bVar;
            }

            @Override // js.c.AbstractC0267c
            public final File a() {
                boolean z10 = this.f20545e;
                b bVar = this.f20546f;
                File file = this.f20553a;
                if (!z10 && this.f20543c == null) {
                    Function1<File, Boolean> function1 = c.this.f20536c;
                    boolean z11 = false;
                    if (function1 != null && !function1.invoke(file).booleanValue()) {
                        z11 = true;
                    }
                    if (z11) {
                        return null;
                    }
                    File[] listFiles = file.listFiles();
                    this.f20543c = listFiles;
                    if (listFiles == null) {
                        Function2<File, IOException, Unit> function2 = c.this.f20538e;
                        if (function2 != null) {
                            function2.invoke(file, new AccessDeniedException(this.f20553a, null, "Cannot list files in a directory", 2, null));
                        }
                        this.f20545e = true;
                    }
                }
                File[] fileArr = this.f20543c;
                if (fileArr != null) {
                    int i10 = this.f20544d;
                    Intrinsics.c(fileArr);
                    if (i10 < fileArr.length) {
                        File[] fileArr2 = this.f20543c;
                        Intrinsics.c(fileArr2);
                        int i11 = this.f20544d;
                        this.f20544d = i11 + 1;
                        return fileArr2[i11];
                    }
                }
                if (!this.f20542b) {
                    this.f20542b = true;
                    return file;
                }
                Function1<File, Unit> function12 = c.this.f20537d;
                if (function12 != null) {
                    function12.invoke(file);
                }
                return null;
            }
        }

        /* compiled from: FileTreeWalk.kt */
        /* renamed from: js.c$b$b, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C0265b extends AbstractC0267c {

            /* renamed from: b, reason: collision with root package name */
            public boolean f20547b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0265b(@NotNull File rootFile) {
                super(rootFile);
                Intrinsics.checkNotNullParameter(rootFile, "rootFile");
            }

            @Override // js.c.AbstractC0267c
            public final File a() {
                if (this.f20547b) {
                    return null;
                }
                this.f20547b = true;
                return this.f20553a;
            }
        }

        /* compiled from: FileTreeWalk.kt */
        /* renamed from: js.c$b$c, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C0266c extends a {

            /* renamed from: b, reason: collision with root package name */
            public boolean f20548b;

            /* renamed from: c, reason: collision with root package name */
            public File[] f20549c;

            /* renamed from: d, reason: collision with root package name */
            public int f20550d;

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ b f20551e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0266c(@NotNull b bVar, File rootDir) {
                super(rootDir);
                Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                this.f20551e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:31:0x0065, code lost:
            
                if (r0.length == 0) goto L33;
             */
            @Override // js.c.AbstractC0267c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final File a() {
                Function2<File, IOException, Unit> function2;
                boolean z10 = this.f20548b;
                b bVar = this.f20551e;
                File file = this.f20553a;
                if (!z10) {
                    Function1<File, Boolean> function1 = c.this.f20536c;
                    boolean z11 = false;
                    if (function1 != null && !function1.invoke(file).booleanValue()) {
                        z11 = true;
                    }
                    if (z11) {
                        return null;
                    }
                    this.f20548b = true;
                    return file;
                }
                File[] fileArr = this.f20549c;
                if (fileArr != null) {
                    int i10 = this.f20550d;
                    Intrinsics.c(fileArr);
                    if (i10 >= fileArr.length) {
                        Function1<File, Unit> function12 = c.this.f20537d;
                        if (function12 != null) {
                            function12.invoke(file);
                        }
                        return null;
                    }
                }
                if (this.f20549c == null) {
                    File[] listFiles = file.listFiles();
                    this.f20549c = listFiles;
                    if (listFiles == null && (function2 = c.this.f20538e) != null) {
                        function2.invoke(file, new AccessDeniedException(this.f20553a, null, "Cannot list files in a directory", 2, null));
                    }
                    File[] fileArr2 = this.f20549c;
                    if (fileArr2 != null) {
                        Intrinsics.c(fileArr2);
                    }
                    Function1<File, Unit> function13 = c.this.f20537d;
                    if (function13 != null) {
                        function13.invoke(file);
                    }
                    return null;
                }
                File[] fileArr3 = this.f20549c;
                Intrinsics.c(fileArr3);
                int i11 = this.f20550d;
                this.f20550d = i11 + 1;
                return fileArr3[i11];
            }
        }

        /* compiled from: FileTreeWalk.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class d {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f20552a;

            static {
                int[] iArr = new int[FileWalkDirection.values().length];
                try {
                    iArr[FileWalkDirection.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FileWalkDirection.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f20552a = iArr;
            }
        }

        public b() {
            ArrayDeque<AbstractC0267c> arrayDeque = new ArrayDeque<>();
            this.f20540c = arrayDeque;
            boolean isDirectory = c.this.f20534a.isDirectory();
            File file = c.this.f20534a;
            if (isDirectory) {
                arrayDeque.push(b(file));
            } else if (file.isFile()) {
                arrayDeque.push(new C0265b(file));
            } else {
                this.f39226a = p0.Done;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // zr.b
        public final void a() {
            T t7;
            File a10;
            while (true) {
                ArrayDeque<AbstractC0267c> arrayDeque = this.f20540c;
                AbstractC0267c peek = arrayDeque.peek();
                if (peek == null) {
                    t7 = 0;
                    break;
                }
                a10 = peek.a();
                if (a10 == null) {
                    arrayDeque.pop();
                } else if (Intrinsics.a(a10, peek.f20553a) || !a10.isDirectory() || arrayDeque.size() >= c.this.f20539f) {
                    break;
                } else {
                    arrayDeque.push(b(a10));
                }
            }
            t7 = a10;
            if (t7 != 0) {
                this.f39227b = t7;
                this.f39226a = p0.Ready;
            } else {
                this.f39226a = p0.Done;
            }
        }

        public final a b(File file) {
            int i10 = d.f20552a[c.this.f20535b.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    return new a(this, file);
                }
                throw new NoWhenBranchMatchedException();
            }
            return new C0266c(this, file);
        }
    }

    /* compiled from: FileTreeWalk.kt */
    /* renamed from: js.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC0267c {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final File f20553a;

        public AbstractC0267c(@NotNull File root) {
            Intrinsics.checkNotNullParameter(root, "root");
            this.f20553a = root;
        }

        public abstract File a();
    }

    public c(File file, FileWalkDirection fileWalkDirection, Function1 function1, Function1 function12, Function2 function2, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        fileWalkDirection = (i11 & 2) != 0 ? FileWalkDirection.TOP_DOWN : fileWalkDirection;
        i10 = (i11 & 32) != 0 ? a.e.API_PRIORITY_OTHER : i10;
        this.f20534a = file;
        this.f20535b = fileWalkDirection;
        this.f20536c = function1;
        this.f20537d = function12;
        this.f20538e = function2;
        this.f20539f = i10;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public final Iterator<File> iterator() {
        return new b();
    }
}
