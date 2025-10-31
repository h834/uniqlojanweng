package p9;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardOptionsAdapter.kt */
/* loaded from: classes.dex */
public final class h0 extends RecyclerView.f<a> {

    /* renamed from: d, reason: collision with root package name */
    public final n9.a f27260d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final t f27261e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final d0 f27262f;

    /* compiled from: CardOptionsAdapter.kt */
    /* loaded from: classes.dex */
    public static final class a extends RecyclerView.d0 {

        @NotNull
        public final i9.i0 u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull i9.i0 binding) {
            super(binding.f15082e);
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.u = binding;
        }
    }

    /* compiled from: CardOptionsAdapter.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27263a;

        static {
            int[] iArr = new int[d0.values().length];
            try {
                iArr[d0.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d0.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d0.ADD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27263a = iArr;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x003b, code lost:
    
        if (r4 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h0(n9.a aVar, @NotNull t viewModel) {
        d0 d0Var;
        int normalImageRes;
        Intrinsics.checkNotNullParameter(viewModel, "cardListViewModel");
        this.f27260d = aVar;
        this.f27261e = viewModel;
        d0.Companion.getClass();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (aVar != null) {
            if (aVar.f24301c) {
                d0Var = d0.DEFAULT;
            } else {
                d0 d0Var2 = d0.NORMAL;
                ArrayList O = zr.z.O(d0Var2.getImages());
                normalImageRes = d0Var2.getNormalImageRes(aVar);
                O.set(0, Integer.valueOf(normalImageRes));
                d0Var2.setImages(O);
                d0Var = d0Var2;
            }
        }
        d0Var = d0.ADD;
        if (!viewModel.f27324p.f15693c.f20727c) {
            ArrayList O2 = zr.z.O(d0Var.getTitles());
            O2.remove(1);
            d0Var.setTitles(O2);
            ArrayList O3 = zr.z.O(d0Var.getImages());
            O3.remove(1);
            d0Var.setImages(O3);
        }
        this.f27262f = d0Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int m() {
        return this.f27262f.getTitles().size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(a aVar, int i10) {
        boolean z10;
        a holder = aVar;
        Intrinsics.checkNotNullParameter(holder, "holder");
        i9.i0 i0Var = holder.u;
        Context context = i0Var.f15082e.getContext();
        d0 d0Var = this.f27262f;
        String title = context.getString(d0Var.getTitles().get(i10).intValue());
        Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
        Drawable itemImage = j0.a.getDrawable(context, d0Var.getImages().get(i10).intValue());
        int i11 = b.f27263a[d0Var.ordinal()];
        final ?? r52 = 0;
        boolean z11 = true;
        z11 = true;
        z11 = true;
        z11 = true;
        z11 = true;
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    t tVar = this.f27261e;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            if (tVar.G.f15072b < 2) {
                                r52 = 1;
                            }
                            if (r52 == 0) {
                                title = context.getString(R.string.text_uqpay_regist_credit_card_up_to_2);
                                Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
                            }
                            View view = i0Var.f15082e;
                            final int i12 = z11 ? 1 : 0;
                            view.setOnClickListener(new View.OnClickListener(this) { // from class: p9.g0

                                /* renamed from: b, reason: collision with root package name */
                                public final /* synthetic */ h0 f27253b;

                                {
                                    this.f27253b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i13 = i12;
                                    h0 this$0 = this.f27253b;
                                    switch (i13) {
                                        case 0:
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            n9.a account = this$0.f27260d;
                                            if (account != null) {
                                                t tVar2 = this$0.f27261e;
                                                tVar2.getClass();
                                                Intrinsics.checkNotNullParameter(account, "account");
                                                if (!aj.t.U()) {
                                                    tVar2.u.c(y9.g.f36739a);
                                                    tVar2.D(account);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        default:
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            this$0.f27261e.y(e1.CREDITCARD);
                                            return;
                                    }
                                }
                            });
                            z10 = r52;
                        } else if (tVar.f27324p.f15693c.f20727c) {
                            boolean z12 = !tVar.I.f15069b;
                            if (!z12) {
                                String string = context.getString(R.string.text_uqpay_register_d_pay_up_to_01);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                title = string;
                            }
                            View view2 = i0Var.f15082e;
                            final int i13 = z11 ? 1 : 0;
                            view2.setOnClickListener(new View.OnClickListener(this) { // from class: p9.e0

                                /* renamed from: b, reason: collision with root package name */
                                public final /* synthetic */ h0 f27245b;

                                {
                                    this.f27245b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    int i14 = i13;
                                    h0 this$0 = this.f27245b;
                                    switch (i14) {
                                        case 0:
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            this$0.f27261e.z(false);
                                            return;
                                        default:
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            this$0.f27261e.y(e1.DPAY);
                                            return;
                                    }
                                }
                            });
                            z11 = z12;
                        } else {
                            if (tVar.G.f15072b < 2) {
                                r52 = 1;
                            }
                            if (r52 == 0) {
                                title = context.getString(R.string.text_uqpay_regist_credit_card_up_to_2);
                                Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
                            }
                            View view3 = i0Var.f15082e;
                            final int i14 = z11 ? 1 : 0;
                            view3.setOnClickListener(new View.OnClickListener(this) { // from class: p9.f0

                                /* renamed from: b, reason: collision with root package name */
                                public final /* synthetic */ h0 f27248b;

                                {
                                    this.f27248b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    int i15 = i14;
                                    h0 this$0 = this.f27248b;
                                    switch (i15) {
                                        case 0:
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            n9.a aVar2 = this$0.f27260d;
                                            if (aVar2 != null) {
                                                this$0.f27261e.B(aVar2);
                                                return;
                                            }
                                            return;
                                        default:
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            this$0.f27261e.y(e1.CREDITCARD);
                                            return;
                                    }
                                }
                            });
                            z10 = r52;
                        }
                    } else {
                        if (tVar.H.f15072b < 1) {
                            r52 = 1;
                        }
                        if (r52 == 0) {
                            title = context.getString(R.string.text_uqpay_regist_bankpay_up_to_1);
                            Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
                        }
                        i0Var.f15082e.setOnClickListener(new f4.g(this, 2));
                        z10 = r52;
                    }
                    z11 = z10;
                }
            } else if (i10 == 0) {
                i0Var.f15082e.setOnClickListener(new View.OnClickListener(this) { // from class: p9.g0

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ h0 f27253b;

                    {
                        this.f27253b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        int i132 = r52;
                        h0 this$0 = this.f27253b;
                        switch (i132) {
                            case 0:
                                Intrinsics.checkNotNullParameter(this$0, "this$0");
                                n9.a account = this$0.f27260d;
                                if (account != null) {
                                    t tVar2 = this$0.f27261e;
                                    tVar2.getClass();
                                    Intrinsics.checkNotNullParameter(account, "account");
                                    if (!aj.t.U()) {
                                        tVar2.u.c(y9.g.f36739a);
                                        tVar2.D(account);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                Intrinsics.checkNotNullParameter(this$0, "this$0");
                                this$0.f27261e.y(e1.CREDITCARD);
                                return;
                        }
                    }
                });
            } else {
                i0Var.f15082e.setOnClickListener(new f4.o(this, 2));
            }
        } else if (i10 == 0) {
            i0Var.f15082e.setOnClickListener(new View.OnClickListener(this) { // from class: p9.e0

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ h0 f27245b;

                {
                    this.f27245b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view32) {
                    int i142 = r52;
                    h0 this$0 = this.f27245b;
                    switch (i142) {
                        case 0:
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            this$0.f27261e.z(false);
                            return;
                        default:
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            this$0.f27261e.y(e1.DPAY);
                            return;
                    }
                }
            });
        } else {
            i0Var.f15082e.setOnClickListener(new View.OnClickListener(this) { // from class: p9.f0

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ h0 f27248b;

                {
                    this.f27248b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    int i15 = r52;
                    h0 this$0 = this.f27248b;
                    switch (i15) {
                        case 0:
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            n9.a aVar2 = this$0.f27260d;
                            if (aVar2 != null) {
                                this$0.f27261e.B(aVar2);
                                return;
                            }
                            return;
                        default:
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            this$0.f27261e.y(e1.CREDITCARD);
                            return;
                    }
                }
            });
        }
        if (itemImage != null) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(itemImage, "itemImage");
            i0Var.p0(title);
            i0Var.o0(itemImage);
            i0Var.n0(z11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.d0 u(RecyclerView parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater from = LayoutInflater.from(parent.getContext());
        int i11 = i9.i0.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        i9.i0 i0Var = (i9.i0) h1.v.Y(from, R.layout.lib_payment_cell_card_option, parent, false, null);
        Intrinsics.checkNotNullExpressionValue(i0Var, "inflate(...)");
        return new a(i0Var);
    }
}
