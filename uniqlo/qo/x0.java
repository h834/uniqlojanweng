package qo;

import am.e;
import com.uniqlo.sg.catalogue.R;
import h1.k;
import ij.ix;
import ij.y2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterStoreSectionCell.kt */
/* loaded from: classes2.dex */
public final class x0 extends c0 {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f28780l = 0;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final dm.y f28781i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final dm.w f28782j;

    /* renamed from: k, reason: collision with root package name */
    public ix f28783k;

    /* compiled from: FilterStoreSectionCell.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28784a;

        static {
            int[] iArr = new int[e.c.values().length];
            try {
                iArr[e.c.STORE_AND_ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.c.STORE_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f28784a = iArr;
        }
    }

    /* compiled from: BindingExt.kt */
    /* loaded from: classes2.dex */
    public static final class b extends k.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h1.k f28785a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ x0 f28786b;

        public b(h1.n nVar, x0 x0Var) {
            this.f28785a = nVar;
            this.f28786b = x0Var;
        }

        @Override // h1.k.a
        public final void e(int i10, @NotNull h1.k sender) {
            Intrinsics.checkNotNullParameter(sender, "sender");
            if (sender instanceof h1.n) {
                h1.n nVar = (h1.n) sender;
                x0 x0Var = this.f28786b;
                ix ixVar = x0Var.f28783k;
                if (ixVar != null) {
                    ixVar.C.setEnabled(lj.g.b(nVar));
                    ix ixVar2 = x0Var.f28783k;
                    if (ixVar2 != null) {
                        Intrinsics.checkNotNullParameter(nVar, "<this>");
                        ixVar2.E.setEnabled(nVar.f15069b);
                        return;
                    }
                    Intrinsics.k("contentBinding");
                    throw null;
                }
                Intrinsics.k("contentBinding");
                throw null;
            }
            StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
            o10.append(this.f28785a);
            throw new IllegalStateException(o10.toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(@NotNull dm.y filterViewModel, @NotNull dm.w viewModel, boolean z10) {
        super(viewModel, R.layout.view_search_filter_store, em.b.STORE, z10);
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f28781i = filterViewModel;
        this.f28782j = viewModel;
    }

    public final void A(@NotNull e.c inventoryCondition) {
        Intrinsics.checkNotNullParameter(inventoryCondition, "inventoryCondition");
        int i10 = a.f28784a[inventoryCondition.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                ix ixVar = this.f28783k;
                if (ixVar != null) {
                    ixVar.D.setChecked(true);
                    return;
                } else {
                    Intrinsics.k("contentBinding");
                    throw null;
                }
            }
            ix ixVar2 = this.f28783k;
            if (ixVar2 != null) {
                ixVar2.E.setChecked(true);
                return;
            } else {
                Intrinsics.k("contentBinding");
                throw null;
            }
        }
        ix ixVar3 = this.f28783k;
        if (ixVar3 != null) {
            ixVar3.C.setChecked(true);
        } else {
            Intrinsics.k("contentBinding");
            throw null;
        }
    }

    public final void B(@NotNull e.g store) {
        CharSequence charSequence;
        String string;
        Intrinsics.checkNotNullParameter(store, "store");
        ix ixVar = this.f28783k;
        if (ixVar != null) {
            boolean z10 = store instanceof e.g.a;
            if (z10) {
                if (ixVar != null) {
                    charSequence = ixVar.f15082e.getContext().getText(R.string.text_search_filter_select_store_message_01);
                } else {
                    Intrinsics.k("contentBinding");
                    throw null;
                }
            } else {
                charSequence = store.f1255b;
            }
            ixVar.G.setText(charSequence);
            ix ixVar2 = this.f28783k;
            if (ixVar2 != null) {
                if (z10) {
                    if (ixVar2 != null) {
                        string = ixVar2.f15082e.getContext().getString(R.string.text_search_filter_select_store);
                    } else {
                        Intrinsics.k("contentBinding");
                        throw null;
                    }
                } else if (ixVar2 != null) {
                    string = ixVar2.f15082e.getContext().getString(R.string.text_search_filter_change_store);
                } else {
                    Intrinsics.k("contentBinding");
                    throw null;
                }
                ixVar2.F.setText(string);
                this.f28782j.t(em.c.STORE, !z10);
                return;
            }
            Intrinsics.k("contentBinding");
            throw null;
        }
        Intrinsics.k("contentBinding");
        throw null;
    }

    @Override // qo.c0, hp.a
    /* renamed from: y */
    public final void w(@NotNull y2 viewBinding, int i10) {
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        super.w(viewBinding, i10);
        h1.v vVar = z().C.f15101b;
        Intrinsics.d(vVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.databinding.ViewSearchFilterStoreBinding");
        this.f28783k = (ix) vVar;
        h1.n u = this.f28782j.u(em.c.STORE);
        u.h(new b(u, this));
        ix ixVar = this.f28783k;
        if (ixVar != null) {
            ixVar.C.setOnClickListener(new s9.b(this, 6));
            ix ixVar2 = this.f28783k;
            if (ixVar2 != null) {
                ixVar2.D.setOnClickListener(new f4.d(this, 14));
                ix ixVar3 = this.f28783k;
                if (ixVar3 != null) {
                    ixVar3.E.setOnClickListener(new f4.e(this, 12));
                    ix ixVar4 = this.f28783k;
                    if (ixVar4 != null) {
                        ixVar4.F.setOnClickListener(new f4.o(this, 13));
                        return;
                    } else {
                        Intrinsics.k("contentBinding");
                        throw null;
                    }
                }
                Intrinsics.k("contentBinding");
                throw null;
            }
            Intrinsics.k("contentBinding");
            throw null;
        }
        Intrinsics.k("contentBinding");
        throw null;
    }
}
