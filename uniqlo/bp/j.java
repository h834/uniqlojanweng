package bp;

import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.yy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.r1;
import zr.p;
import zr.q;

/* compiled from: StyleHintListPagingAdapter.kt */
/* loaded from: classes2.dex */
public final class j extends PagingAdapter<h> {

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final vm.i f6910w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final vm.f f6911x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull k factory, @NotNull vm.i viewModel, @NotNull vm.f filterViewModel) {
        super(factory, false, 20);
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        this.f6910w = viewModel;
        this.f6911x = filterViewModel;
    }

    @Override // com.fastretailing.design.paging.PagingAdapter
    public final boolean M() {
        if (this.f8184r.size() <= 2) {
            return true;
        }
        return false;
    }

    public final void T(@NotNull List<r1> content) {
        Intrinsics.checkNotNullParameter(content, "content");
        as.b bVar = new as.b();
        bVar.add(i.f6909a);
        bVar.add(f.f6890a);
        List<r1> list = content;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new e((r1) it.next()));
        }
        bVar.addAll(arrayList);
        S(zr.o.a(bVar), true);
    }

    @Override // com.fastretailing.design.paging.PagingAdapter, d9.q
    public final View h(@NotNull RecyclerView parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        int i10 = yy.I;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        yy yyVar = (yy) v.Y(from, R.layout.view_style_hint_list_filter, parent, false, null);
        Intrinsics.checkNotNullExpressionValue(yyVar, "inflate(...)");
        vm.i iVar = this.f6910w;
        yyVar.o0(iVar);
        vm.f fVar = this.f6911x;
        yyVar.n0(fVar);
        List e10 = p.e(new cp.p(wm.f.GENDER, iVar, fVar), new cp.p(wm.f.HEIGHT, iVar, fVar), new cp.p(wm.f.SIZE, iVar, fVar), new cp.p(wm.f.COLOR, iVar, fVar));
        gp.e eVar = new gp.e();
        eVar.F();
        eVar.E(e10);
        yyVar.F.setAdapter(eVar);
        return yyVar.f15082e;
    }
}
