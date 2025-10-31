package vt;

import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Timber.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0488a f33658a = new C0488a(0);

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static volatile b[] f33659b;

    /* compiled from: Timber.kt */
    /* renamed from: vt.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0488a extends b {
        public C0488a(int i10) {
        }

        @Override // vt.a.b
        public final void a(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (b bVar : a.f33659b) {
                bVar.a(str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // vt.a.b
        public final void b(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (b bVar : a.f33659b) {
                bVar.b(str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // vt.a.b
        public final void c(Throwable th2) {
            for (b bVar : a.f33659b) {
                bVar.c(th2);
            }
        }

        @Override // vt.a.b
        public final void d(Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (b bVar : a.f33659b) {
                bVar.d(th2, str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // vt.a.b
        public final void e(@NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (b bVar : a.f33659b) {
                bVar.e(Arrays.copyOf(args, args.length));
            }
        }

        @Override // vt.a.b
        public final void f(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (b bVar : a.f33659b) {
                bVar.f(str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // vt.a.b
        public final void g(String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (b bVar : a.f33659b) {
                bVar.g(str, Arrays.copyOf(args, args.length));
            }
        }

        @Override // vt.a.b
        public final void h(Throwable th2) {
            for (b bVar : a.f33659b) {
                bVar.h(th2);
            }
        }

        @Override // vt.a.b
        public final void i(Throwable th2, String str, @NotNull Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            for (b bVar : a.f33659b) {
                bVar.i(th2, str, Arrays.copyOf(args, args.length));
            }
        }

        @NotNull
        public final void j(@NotNull String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            b[] bVarArr = a.f33659b;
            int length = bVarArr.length;
            int i10 = 0;
            while (i10 < length) {
                b bVar = bVarArr[i10];
                i10++;
                bVar.f33660a.set(tag);
            }
        }
    }

    /* compiled from: Timber.kt */
    /* loaded from: classes2.dex */
    public static abstract class b {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final ThreadLocal<String> f33660a = new ThreadLocal<>();

        public abstract void a(String str, @NotNull Object... objArr);

        public abstract void b(String str, @NotNull Object... objArr);

        public abstract void c(Throwable th2);

        public abstract void d(Throwable th2, String str, @NotNull Object... objArr);

        public abstract void e(@NotNull Object... objArr);

        public abstract void f(String str, @NotNull Object... objArr);

        public abstract void g(String str, @NotNull Object... objArr);

        public abstract void h(Throwable th2);

        public abstract void i(Throwable th2, String str, @NotNull Object... objArr);
    }

    static {
        new ArrayList();
        f33659b = new b[0];
    }
}
