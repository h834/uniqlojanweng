package l0;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import l0.f;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22021a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22022b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22023c;

    public /* synthetic */ h(Object obj, int i10, int i11) {
        this.f22021a = i11;
        this.f22023c = obj;
        this.f22022b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f22021a;
        int i11 = this.f22022b;
        Object obj = this.f22023c;
        switch (i10) {
            case 0:
                ((f.e) obj).c(i11);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                View view = (View) sideSheetBehavior.f9420x.get();
                if (view != null) {
                    sideSheetBehavior.A(i11, view, false);
                    return;
                }
                return;
        }
    }
}
