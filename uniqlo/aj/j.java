package aj;

import aj.h;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.skydoves.balloon.radius.RadiusLayout;
import com.skydoves.balloon.vectortext.VectorTextView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Balloon.kt */
/* loaded from: classes2.dex */
public final class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f1078a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1079b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View[] f1080c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f1081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f1082e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1083f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f1084i;

    public j(h hVar, View view, View[] viewArr, h hVar2, View view2, int i10, int i11) {
        this.f1078a = hVar;
        this.f1079b = view;
        this.f1080c = viewArr;
        this.f1081d = hVar2;
        this.f1082e = view2;
        this.f1083f = i10;
        this.f1084i = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f1078a;
        View view = this.f1079b;
        Boolean valueOf = Boolean.valueOf(hVar.i(view));
        if (!valueOf.booleanValue()) {
            valueOf = null;
        }
        if (valueOf != null) {
            valueOf.booleanValue();
            h.a aVar = hVar.f1032b;
            aVar.getClass();
            hVar.f1036f = true;
            long j10 = aVar.H;
            if (j10 != -1) {
                ((Handler) hVar.f1038p.getValue()).postDelayed((d) hVar.f1039q.getValue(), j10);
            }
            boolean r10 = hVar.r();
            bj.a aVar2 = hVar.f1033c;
            if (r10) {
                RadiusLayout radiusLayout = aVar2.f6831d;
                Intrinsics.checkNotNullExpressionValue(radiusLayout, "binding.balloonCard");
                hVar.w(radiusLayout);
            } else {
                VectorTextView vectorTextView = aVar2.f6833f;
                Intrinsics.checkNotNullExpressionValue(vectorTextView, "binding.balloonText");
                RadiusLayout radiusLayout2 = aVar2.f6831d;
                Intrinsics.checkNotNullExpressionValue(radiusLayout2, "binding.balloonCard");
                hVar.t(vectorTextView, radiusLayout2);
            }
            aVar2.f6828a.measure(0, 0);
            aVar.getClass();
            PopupWindow popupWindow = hVar.f1034d;
            popupWindow.setWidth(hVar.q());
            popupWindow.setHeight(hVar.o());
            aVar2.f6833f.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            h.e(hVar, view);
            hVar.s();
            h.d(hVar);
            View[] viewArr = this.f1080c;
            aVar.getClass();
            aVar.getClass();
            h.a(hVar);
            aVar2.f6829b.post(new n1.g(hVar, 20));
            h hVar2 = this.f1081d;
            PopupWindow popupWindow2 = hVar2.f1034d;
            int i10 = hVar2.f1032b.R;
            View view2 = this.f1082e;
            popupWindow2.showAsDropDown(view2, (((view2.getMeasuredWidth() / 2) - (hVar2.q() / 2)) + this.f1083f) * i10, this.f1084i);
        }
    }
}
