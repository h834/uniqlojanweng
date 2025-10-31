package jc;

import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import w0.j;

/* compiled from: BottomSheetBehavior.java */
/* loaded from: classes2.dex */
public final class c implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17900a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f17901b;

    public c(BottomSheetBehavior bottomSheetBehavior, int i10) {
        this.f17901b = bottomSheetBehavior;
        this.f17900a = i10;
    }

    @Override // w0.j
    public final boolean a(@NonNull View view) {
        this.f17901b.K(this.f17900a);
        return true;
    }
}
