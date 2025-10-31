package po;

import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import ij.io;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27803a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f27804b;

    public /* synthetic */ m(p pVar, int i10) {
        this.f27803a = i10;
        this.f27804b = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f27803a;
        p this$0 = this.f27804b;
        PagingAdapter.ScrollControlLayoutManager scrollControlLayoutManager = null;
        switch (i10) {
            case 0:
                int i11 = p.D0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.D() && this$0.O != null) {
                    io ioVar = this$0.f27825w0;
                    if (ioVar != null) {
                        RecyclerView.n layoutManager = ioVar.K.getLayoutManager();
                        if (layoutManager instanceof PagingAdapter.ScrollControlLayoutManager) {
                            scrollControlLayoutManager = (PagingAdapter.ScrollControlLayoutManager) layoutManager;
                        }
                        if (scrollControlLayoutManager != null) {
                            scrollControlLayoutManager.p1(this$0.f27828z0, this$0.A0);
                            return;
                        }
                        return;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                return;
            default:
                int i12 = p.D0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                io ioVar2 = this$0.f27825w0;
                if (ioVar2 != null) {
                    LinearLayout productSearchListContainer = ioVar2.L;
                    Intrinsics.checkNotNullExpressionValue(productSearchListContainer, "productSearchListContainer");
                    productSearchListContainer.setVisibility(8);
                    io ioVar3 = this$0.f27825w0;
                    if (ioVar3 != null) {
                        ioVar3.C.setVisibility(8);
                        return;
                    } else {
                        Intrinsics.k("binding");
                        throw null;
                    }
                }
                Intrinsics.k("binding");
                throw null;
        }
    }
}
