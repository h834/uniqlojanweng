package mo;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.uniqlo.sg.catalogue.R;
import ij.mq;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: ButtonWithModalGroupView.kt */
/* loaded from: classes2.dex */
public final class e extends ip.a<mq> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.e f23364d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final m1 f23365e;

    public e(@NotNull ek.e data, @NotNull zl.c viewModel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f23364d = data;
        this.f23365e = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.layout_button_with_modal_group;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof e)) {
            if (Intrinsics.a(this.f23364d, ((e) other).f23364d)) {
                return true;
            }
        }
        return false;
    }

    @Override // ip.a
    public final void w(mq mqVar, int i10) {
        RecyclerView.n nVar;
        ek.f fVar;
        gp.e eVar;
        mq viewBinding = mqVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        ek.e eVar2 = this.f23364d;
        List<ek.o> list = eVar2.f13050c;
        if (list != null) {
            RecyclerView recyclerView = viewBinding.D;
            if (eVar2.f13049b) {
                recyclerView.getLayoutParams().width = -2;
                recyclerView.getContext();
                nVar = new LinearLayoutManager(0);
            } else {
                recyclerView.getLayoutParams().width = 0;
                FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(recyclerView.getContext());
                flexboxLayoutManager.f1(0);
                flexboxLayoutManager.g1(1);
                if (flexboxLayoutManager.f8358z != 2) {
                    flexboxLayoutManager.f8358z = 2;
                    flexboxLayoutManager.z0();
                }
                flexboxLayoutManager.e1(2);
                nVar = flexboxLayoutManager;
            }
            recyclerView.setLayoutManager(nVar);
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setAdapter(new gp.e());
            List<ek.o> list2 = list;
            ArrayList arrayList = new ArrayList(zr.q.i(list2));
            for (ek.o oVar : list2) {
                Unit unit = null;
                if (oVar instanceof ek.f) {
                    fVar = (ek.f) oVar;
                } else {
                    fVar = null;
                }
                if (fVar != null) {
                    RecyclerView.f adapter = recyclerView.getAdapter();
                    if (adapter instanceof gp.e) {
                        eVar = (gp.e) adapter;
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        eVar.D(new f((ek.f) oVar, this.f23365e));
                        unit = Unit.f21786a;
                    }
                }
                arrayList.add(unit);
            }
        }
    }

    @Override // ip.a
    public final mq x(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i10 = mq.E;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        mq mqVar = (mq) h1.v.s(R.layout.layout_button_with_modal_group, view, null);
        Intrinsics.checkNotNullExpressionValue(mqVar, "bind(...)");
        return mqVar;
    }
}
