package e5;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;

/* compiled from: FragmentStateAdapter.java */
/* loaded from: classes.dex */
public final class c extends h0.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f12500a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f12501b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f12502c;

    public c(b bVar, Fragment fragment, FrameLayout frameLayout) {
        this.f12502c = bVar;
        this.f12500a = fragment;
        this.f12501b = frameLayout;
    }

    @Override // androidx.fragment.app.h0.m
    public final void m(@NonNull h0 h0Var, @NonNull Fragment fragment, @NonNull View view, Bundle bundle) {
        if (fragment == this.f12500a) {
            h0Var.j0(this);
            this.f12502c.getClass();
            b.C(view, this.f12501b);
        }
    }
}
