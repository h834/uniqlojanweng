package androidx.fragment.app;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.lifecycle.k;

/* compiled from: Fragment.java */
/* loaded from: classes.dex */
public final class p implements androidx.lifecycle.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f3529a;

    public p(Fragment fragment) {
        this.f3529a = fragment;
    }

    @Override // androidx.lifecycle.p
    public final void f(@NonNull androidx.lifecycle.r rVar, @NonNull k.a aVar) {
        View view;
        if (aVar == k.a.ON_STOP && (view = this.f3529a.O) != null) {
            view.cancelPendingInputEvents();
        }
    }
}
