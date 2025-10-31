package lj;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class q0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f22532a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22533b;

    public /* synthetic */ q0(View view, int i10) {
        this.f22532a = view;
        this.f22533b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View this_extendTouchArea = this.f22532a;
        Intrinsics.checkNotNullParameter(this_extendTouchArea, "$this_extendTouchArea");
        Rect rect = new Rect();
        this_extendTouchArea.getHitRect(rect);
        int i10 = rect.top;
        int i11 = this.f22533b;
        rect.top = i10 - i11;
        rect.bottom += i11;
        rect.left -= i11;
        rect.right += i11;
        Object parent = this_extendTouchArea.getParent();
        Intrinsics.d(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTouchDelegate(new TouchDelegate(rect, this_extendTouchArea));
    }
}
