package ao;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.ff;
import ij.p8;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import lj.s0;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.z;

/* compiled from: NormalOrderCell.kt */
/* loaded from: classes2.dex */
public final class g extends hp.a<p8> {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f6109f = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ql.i f6110d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final h f6111e;

    /* compiled from: NormalOrderCell.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6112a;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.PICKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l.SHIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l.SHIP_US.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6112a = iArr;
        }
    }

    public g(@NotNull ql.i viewModel, @NotNull h item) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        this.f6110d = viewModel;
        this.f6111e = item;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_normal_order;
    }

    @Override // hp.a
    public final void w(p8 p8Var, int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i11;
        List list;
        boolean z15;
        boolean z16;
        boolean z17;
        p8 viewBinding = p8Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        h hVar = this.f6111e;
        boolean z18 = hVar.f6123l;
        boolean z19 = hVar.h;
        boolean z20 = hVar.f6120i;
        if (!z18 && z19 && z20) {
            z10 = true;
        } else {
            z10 = false;
        }
        LinearLayout statusBar = viewBinding.J;
        Intrinsics.checkNotNullExpressionValue(statusBar, "statusBar");
        s0.f(statusBar, z10);
        if (z20) {
            LinearLayout linearLayout = viewBinding.J;
            linearLayout.removeAllViews();
            l lVar = hVar.f6121j;
            if (lVar == null) {
                i11 = -1;
            } else {
                i11 = a.f6112a[lVar.ordinal()];
            }
            if (i11 != -1) {
                if (i11 != 1) {
                    if (i11 != 2 && i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    list = zr.p.e(Integer.valueOf(R.string.text_order_status_bar_shippng_status_01), Integer.valueOf(R.string.text_order_status_bar_shippng_status_02), Integer.valueOf(R.string.text_order_status_bar_shippng_status_03), Integer.valueOf(R.string.text_order_status_bar_shippng_status_04));
                } else {
                    list = zr.p.e(Integer.valueOf(R.string.text_order_status_bar_store_pickup_status_01), Integer.valueOf(R.string.text_order_status_bar_store_pickup_status_02), Integer.valueOf(R.string.text_order_status_bar_store_pickup_status_03), Integer.valueOf(R.string.text_order_status_bar_store_pickup_status_04));
                }
            } else {
                list = b0.f39229a;
            }
            Iterator it = list.iterator();
            int i12 = 0;
            while (it.hasNext()) {
                int i13 = i12 + 1;
                int intValue = ((Number) it.next()).intValue();
                View inflate = LayoutInflater.from(viewBinding.f15082e.getContext()).inflate(R.layout.cell_status_bar_notch, (ViewGroup) linearLayout, false);
                int i14 = ff.I;
                DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
                ff ffVar = (ff) v.s(R.layout.cell_status_bar_notch, inflate, null);
                if (i12 == 0) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                ffVar.o0(Boolean.valueOf(z15));
                if (i12 == list.size() - 1) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                ffVar.p0(Boolean.valueOf(z16));
                if (i12 < hVar.f6122k) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                ffVar.n0(Boolean.valueOf(z17));
                ffVar.q0(Integer.valueOf(intValue));
                linearLayout.addView(inflate);
                i12 = i13;
            }
        }
        as.b bVar = new as.b();
        String str = hVar.f6114b;
        if (o0.f(str)) {
            Intrinsics.c(str);
            bVar.add(str);
        }
        String str2 = hVar.f6116d;
        if (str2.length() > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            bVar.add(str2);
        }
        String str3 = hVar.f6117e;
        if (str3.length() > 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            bVar.add(str3);
        }
        String z21 = z.z(zr.o.a(bVar), "\n", null, null, null, 62);
        boolean z22 = hVar.f6123l;
        if (!z22 && z19) {
            z13 = true;
        } else {
            z13 = false;
        }
        viewBinding.D.setText(hVar.f6113a);
        TextView detailMessage = viewBinding.C;
        Intrinsics.checkNotNullExpressionValue(detailMessage, "detailMessage");
        if (z21.length() > 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        s0.f(detailMessage, z14);
        detailMessage.setText(z21);
        TextView statusMessage = viewBinding.K;
        statusMessage.setText(hVar.f6118f);
        Intrinsics.checkNotNullExpressionValue(statusMessage, "statusMessage");
        s0.f(statusMessage, z13);
        View orderDivider = viewBinding.E;
        Intrinsics.checkNotNullExpressionValue(orderDivider, "orderDivider");
        s0.f(orderDivider, z13);
        TextView orderReturnDetailButton = viewBinding.H;
        Intrinsics.checkNotNullExpressionValue(orderReturnDetailButton, "orderReturnDetailButton");
        s0.f(orderReturnDetailButton, z22);
        TextView orderOpenMembershipButton = viewBinding.G;
        Intrinsics.checkNotNullExpressionValue(orderOpenMembershipButton, "orderOpenMembershipButton");
        s0.f(orderOpenMembershipButton, hVar.f6125n);
        ImageView orderImage = viewBinding.F;
        Intrinsics.checkNotNullExpressionValue(orderImage, "orderImage");
        lj.z.d(orderImage, hVar.f6115c, null, null, null, Integer.valueOf(R.drawable.ic_message_noimage), false, false, false, null, 4062);
        ql.i iVar = this.f6110d;
        viewBinding.I.setOnClickListener(new f(0, iVar, this));
        orderReturnDetailButton.setOnClickListener(new sn.p(1, iVar, this));
        orderOpenMembershipButton.setOnClickListener(new f4.o(iVar, 9));
    }
}
