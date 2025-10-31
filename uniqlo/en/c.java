package en;

import android.view.View;
import com.uniqlo.ja.catalogue.util.shiftindicator.HorizontalDotsIndicator;
import com.uniqlo.ja.catalogue.util.shiftindicator.a;
import fo.x2;
import kotlin.jvm.internal.Intrinsics;
import rk.u0;
import sn.a;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13340a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f13341b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13342c;

    public /* synthetic */ c(Object obj, int i10, int i11) {
        this.f13340a = i11;
        this.f13342c = obj;
        this.f13341b = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10;
        a.InterfaceC0136a pager;
        int i11 = this.f13340a;
        int i12 = this.f13341b;
        Object obj = this.f13342c;
        switch (i11) {
            case 0:
                HorizontalDotsIndicator this$0 = (HorizontalDotsIndicator) obj;
                int i13 = HorizontalDotsIndicator.f10819x;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.getDotsClickable()) {
                    a.InterfaceC0136a pager2 = this$0.getPager();
                    if (pager2 != null) {
                        i10 = pager2.getCount();
                    } else {
                        i10 = 0;
                    }
                    if (i12 < i10 && (pager = this$0.getPager()) != null) {
                        pager.b(i12);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                a.C0433a this$02 = (a.C0433a) obj;
                int i14 = a.C0433a.f31175f;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                u0 u0Var = this$02.f31177e;
                u0Var.f29849y.i4();
                u0Var.f29846r0.c(Integer.valueOf(i12));
                return;
            default:
                x2.b this$03 = (x2.b) obj;
                int i15 = x2.b.h;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.f14395g.invoke(Integer.valueOf(i12));
                return;
        }
    }
}
