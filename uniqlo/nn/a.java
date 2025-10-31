package nn;

import an.j;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.WindowManager;
import androidx.appcompat.app.b;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import f4.o;
import hr.h0;
import ij.dj;
import java.util.ArrayList;
import jj.ie0;
import jk.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponBarcodeDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends n implements ie0 {

    @NotNull
    public static final C0330a E0;
    public static final /* synthetic */ ts.h<Object>[] F0;
    public ArrayList<String> A0;
    public ObjectAnimator B0;
    public float C0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f24534v0;

    /* renamed from: w0, reason: collision with root package name */
    public w f24535w0;

    /* renamed from: x0, reason: collision with root package name */
    public jk.a f24536x0;

    /* renamed from: z0, reason: collision with root package name */
    public ArrayList<String> f24538z0;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final an.i f24537y0 = j.a(this);

    @NotNull
    public final xq.a D0 = new xq.a();

    /* compiled from: CouponBarcodeDialog.kt */
    /* renamed from: nn.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0330a {
    }

    /* compiled from: CouponBarcodeDialog.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<Boolean, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean bool2 = bool;
            Intrinsics.c(bool2);
            boolean booleanValue = bool2.booleanValue();
            a aVar = a.this;
            if (booleanValue) {
                C0330a c0330a = a.E0;
                aVar.B0();
            } else {
                C0330a c0330a2 = a.E0;
                if (aVar.D()) {
                    aVar.C0 = aVar.f0().getWindow().getAttributes().screenBrightness;
                }
                aVar.A0().F.setProgress(0);
                v s10 = aVar.s();
                if (s10 != null) {
                    WindowManager.LayoutParams attributes = s10.getWindow().getAttributes();
                    attributes.screenBrightness = 1.0f;
                    s10.getWindow().setAttributes(attributes);
                }
                ObjectAnimator ofInt = ObjectAnimator.ofInt(aVar.A0().F, "progress", aVar.A0().F.getMax(), 0);
                ofInt.setDuration(10000L);
                ofInt.addListener(new nn.b(aVar));
                ofInt.start();
                aVar.B0 = ofInt;
            }
            return Unit.f21786a;
        }
    }

    static {
        l lVar = new l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/DialogCouponBarcodeBinding;");
        z.f23717a.getClass();
        F0 = new ts.h[]{lVar};
        E0 = new C0330a();
    }

    public final dj A0() {
        return (dj) this.f24537y0.a(this, F0[0]);
    }

    public final void B0() {
        jk.a aVar = this.f24536x0;
        if (aVar != null) {
            aVar.f20333e.s(R.string.text_brighten_display);
            aVar.f20334f.s(false);
            float f10 = this.C0;
            v s10 = s();
            if (s10 != null) {
                WindowManager.LayoutParams attributes = s10.getWindow().getAttributes();
                attributes.screenBrightness = f10;
                s10.getWindow().setAttributes(attributes);
            }
            ObjectAnimator objectAnimator = this.B0;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                return;
            }
            return;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void O() {
        super.O();
        B0();
        this.D0.d();
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        LayoutInflater from = LayoutInflater.from(g0());
        int i10 = dj.J;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        dj djVar = (dj) h1.v.Y(from, R.layout.dialog_coupon_barcode, null, false, null);
        Intrinsics.checkNotNullExpressionValue(djVar, "inflate(...)");
        this.f24537y0.b(this, F0[0], djVar);
        r0.b bVar = this.f24534v0;
        if (bVar != null) {
            Fragment fragment = this.D;
            Intrinsics.c(fragment);
            this.f24535w0 = (w) new r0(fragment, bVar).a(w.class);
            r0.b bVar2 = this.f24534v0;
            if (bVar2 != null) {
                this.f24536x0 = (jk.a) new r0(this, bVar2).a(jk.a.class);
                dj A0 = A0();
                jk.a aVar = this.f24536x0;
                if (aVar != null) {
                    A0.q0(aVar);
                    if (D()) {
                        this.C0 = f0().getWindow().getAttributes().screenBrightness;
                    }
                    jk.a aVar2 = this.f24536x0;
                    if (aVar2 != null) {
                        h0 r10 = aVar2.f20332d.r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                        or.a.a(or.c.h(r10, null, null, new b(), 3), this.D0);
                        Bundle bundle2 = this.f3302i;
                        if (bundle2 != null) {
                            A0().p0(bundle2.getString("member_id"));
                            ArrayList<String> stringArrayList = bundle2.getStringArrayList("coupon_ids");
                            Intrinsics.d(stringArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
                            this.f24538z0 = stringArrayList;
                            ArrayList<String> stringArrayList2 = bundle2.getStringArrayList("coupon_member_ids");
                            Intrinsics.d(stringArrayList2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
                            this.A0 = stringArrayList2;
                            dj A02 = A0();
                            ArrayList<String> arrayList = this.f24538z0;
                            if (arrayList != null) {
                                A02.n0(arrayList.get(0));
                                dj A03 = A0();
                                ArrayList<String> stringArrayList3 = bundle2.getStringArrayList("coupon_name");
                                Intrinsics.d(stringArrayList3, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
                                stringArrayList3.get(0);
                                A03.o0();
                            } else {
                                Intrinsics.k("couponIds");
                                throw null;
                            }
                        }
                        dj A04 = A0();
                        A04.D.setOnClickListener(new o(this, 6));
                        jk.a aVar3 = this.f24536x0;
                        if (aVar3 != null) {
                            aVar3.s();
                            androidx.appcompat.app.b create = new b.a(g0()).setView(A0().f15082e).create();
                            Intrinsics.checkNotNullExpressionValue(create, "create(...)");
                            return create;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }
}
