package h2;

import android.view.View;
import androidx.media3.common.p;
import com.google.android.material.sidesheet.SideSheetBehavior;
import d2.j;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class y implements j.a, w0.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15453a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15454b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15455c;

    public /* synthetic */ y(Object obj, int i10, int i11) {
        this.f15453a = i11;
        this.f15455c = obj;
        this.f15454b = i10;
    }

    @Override // w0.j
    public final boolean a(View view) {
        ((SideSheetBehavior) this.f15455c).y(this.f15454b);
        return true;
    }

    @Override // d2.j.a
    public final void invoke(Object obj) {
        switch (this.f15453a) {
            case 0:
                ((p.c) obj).D(this.f15454b, ((b1) this.f15455c).f15154l);
                return;
            default:
                ((i2.b) obj).getClass();
                return;
        }
    }
}
