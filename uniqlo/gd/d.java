package gd;

import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import v0.u;
import v0.v0;

/* compiled from: BaseTransientBottomBar.java */
/* loaded from: classes2.dex */
public final class d implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseTransientBottomBar f14749a;

    public d(BaseTransientBottomBar baseTransientBottomBar) {
        this.f14749a = baseTransientBottomBar;
    }

    @Override // v0.u
    @NonNull
    public final v0 b(View view, @NonNull v0 v0Var) {
        int b9 = v0Var.b();
        BaseTransientBottomBar baseTransientBottomBar = this.f14749a;
        baseTransientBottomBar.f9446m = b9;
        baseTransientBottomBar.f9447n = v0Var.c();
        baseTransientBottomBar.f9448o = v0Var.d();
        baseTransientBottomBar.f();
        return v0Var;
    }
}
