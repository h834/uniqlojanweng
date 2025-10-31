package ao;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import ij.gn;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: View.kt */
/* loaded from: classes2.dex */
public final class n implements View.OnLayoutChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PagingAdapter f6148a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f6149b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f6150c;

    public n(PagingAdapter pagingAdapter, List list, m mVar) {
        this.f6148a = pagingAdapter;
        this.f6149b = list;
        this.f6150c = mVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(@NotNull View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.removeOnLayoutChangeListener(this);
        PagingAdapter pagingAdapter = this.f6148a;
        int m4 = pagingAdapter.m();
        ArrayList arrayList = new ArrayList(m4);
        int i18 = 0;
        for (int i19 = 0; i19 < m4; i19++) {
            arrayList.add(pagingAdapter.I(i19));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof g) {
                arrayList2.add(obj);
            }
        }
        Intrinsics.c(this.f6149b);
        if ((!r2.isEmpty()) && (!arrayList2.isEmpty())) {
            m mVar = this.f6150c;
            gn gnVar = mVar.f6133f0;
            if (gnVar != null) {
                RecyclerView.n layoutManager = gnVar.C.getLayoutManager();
                Intrinsics.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int Z0 = linearLayoutManager.Z0();
                if (Z0 != -1) {
                    i18 = Z0;
                }
                m.s0(mVar, arrayList2.subList(i18, linearLayoutManager.a1() + 1));
                return;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }
}
