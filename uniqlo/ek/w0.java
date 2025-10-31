package ek;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final o f13254a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f13255b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final yr.d f13256c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final yr.d f13257d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final yr.d f13258e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final yr.d f13259f;

    /* compiled from: CmsERLayoutBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<Boolean> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z10;
            w0 w0Var = w0.this;
            if (w0Var.a() && (w0Var.f13254a instanceof ek.b)) {
                z10 = true;
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* compiled from: CmsERLayoutBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Boolean> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z10;
            w0 w0Var = w0.this;
            if (w0Var.a() && (w0Var.f13254a instanceof ek.d)) {
                z10 = true;
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* compiled from: CmsERLayoutBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<Boolean> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(!(w0.this.f13254a instanceof f1));
        }
    }

    /* compiled from: CmsERLayoutBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function0<Boolean> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z10;
            w0 w0Var = w0.this;
            if (w0Var.a() && (w0Var.f13254a instanceof q1)) {
                z10 = true;
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    public w0(@NotNull o cmsERLayoutData, boolean z10) {
        Intrinsics.checkNotNullParameter(cmsERLayoutData, "cmsERLayoutData");
        this.f13254a = cmsERLayoutData;
        this.f13255b = z10;
        this.f13256c = yr.e.a(new c());
        this.f13257d = yr.e.a(new b());
        this.f13258e = yr.e.a(new d());
        this.f13259f = yr.e.a(new a());
    }

    public final boolean a() {
        return ((Boolean) this.f13256c.getValue()).booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        if (Intrinsics.a(this.f13254a, w0Var.f13254a) && this.f13255b == w0Var.f13255b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f13255b) + (this.f13254a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "MediaEnhancementCornerLayoutData(cmsERLayoutData=" + this.f13254a + ", isRightAlign=" + this.f13255b + ")";
    }
}
