package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q4.c;

/* compiled from: SavedStateHandleSupport.kt */
/* loaded from: classes.dex */
public final class j0 implements c.b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final q4.c f3723a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3724b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f3725c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final yr.d f3726d;

    /* compiled from: SavedStateHandleSupport.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<k0> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ u0 f3727a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(u0 u0Var) {
            super(0);
            this.f3727a = u0Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final k0 invoke() {
            u0 u0Var = this.f3727a;
            Intrinsics.checkNotNullParameter(u0Var, "<this>");
            return (k0) new r0(u0Var, new i0()).b(k0.class, "androidx.lifecycle.internal.SavedStateHandlesVM");
        }
    }

    public j0(@NotNull q4.c savedStateRegistry, @NotNull u0 viewModelStoreOwner) {
        Intrinsics.checkNotNullParameter(savedStateRegistry, "savedStateRegistry");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        this.f3723a = savedStateRegistry;
        this.f3726d = yr.e.a(new a(viewModelStoreOwner));
    }

    @Override // q4.c.b
    @NotNull
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f3725c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((k0) this.f3726d.getValue()).f3731d.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a10 = ((e0) entry.getValue()).f3713e.a();
            if (!Intrinsics.a(a10, Bundle.EMPTY)) {
                bundle.putBundle(str, a10);
            }
        }
        this.f3724b = false;
        return bundle;
    }

    public final void b() {
        if (!this.f3724b) {
            Bundle a10 = this.f3723a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle bundle = new Bundle();
            Bundle bundle2 = this.f3725c;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            if (a10 != null) {
                bundle.putAll(a10);
            }
            this.f3725c = bundle;
            this.f3724b = true;
        }
    }
}
