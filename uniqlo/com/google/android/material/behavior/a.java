package com.google.android.material.behavior;

import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.f;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import w0.j;

/* compiled from: SwipeDismissBehavior.java */
/* loaded from: classes2.dex */
public final class a implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f9008a;

    public a(SwipeDismissBehavior swipeDismissBehavior) {
        this.f9008a = swipeDismissBehavior;
    }

    @Override // w0.j
    public final boolean a(@NonNull View view) {
        boolean z10;
        SwipeDismissBehavior swipeDismissBehavior = this.f9008a;
        boolean z11 = false;
        if (!swipeDismissBehavior.x(view)) {
            return false;
        }
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.e.d(view) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = swipeDismissBehavior.f8997e;
        if ((i10 == 0 && z10) || (i10 == 1 && !z10)) {
            z11 = true;
        }
        int width = view.getWidth();
        if (z11) {
            width = -width;
        }
        view.offsetLeftAndRight(width);
        view.setAlpha(0.0f);
        SwipeDismissBehavior.b bVar = swipeDismissBehavior.f8994b;
        if (bVar != null) {
            ((f) bVar).a(view);
        }
        return true;
    }
}
