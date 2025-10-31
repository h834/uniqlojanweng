package jd;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import qo.g1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17921a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17922b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f17921a = i10;
        this.f17922b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        int i10 = this.f17921a;
        Object obj = this.f17922b;
        switch (i10) {
            case 0:
                k kVar = (k) obj;
                kVar.getClass();
                if (motionEvent.getAction() == 1) {
                    long currentTimeMillis = System.currentTimeMillis() - kVar.f17934o;
                    if (currentTimeMillis >= 0 && currentTimeMillis <= 300) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        kVar.f17932m = false;
                    }
                    kVar.u();
                    kVar.f17932m = true;
                    kVar.f17934o = System.currentTimeMillis();
                }
                return false;
            default:
                g1 this$0 = (g1) obj;
                int i11 = g1.f28664x;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28670n = true;
                return false;
        }
    }
}
