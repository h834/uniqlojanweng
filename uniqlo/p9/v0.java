package p9;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.r0;
import androidx.viewpager.widget.ViewPager;
import com.uniqlo.sg.catalogue.R;
import i9.u1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardTabFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class v0 extends g9.a implements j9.c {

    /* renamed from: i0, reason: collision with root package name */
    public static final /* synthetic */ int f27352i0 = 0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public u1 f27353h0;

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.g0;
        if (bVar != null) {
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = u1.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        u1 u1Var = (u1) h1.v.Y(inflater, R.layout.lib_payment_fragment_card_tab, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(u1Var, "inflate(...)");
        this.f27353h0 = u1Var;
        androidx.fragment.app.h0 t7 = t();
        Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
        Context g0 = g0();
        Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
        m mVar = new m(g0, t7);
        u1 u1Var2 = this.f27353h0;
        if (u1Var2 != null) {
            u1Var2.F.setAdapter(mVar);
            u1 u1Var3 = this.f27353h0;
            if (u1Var3 != null) {
                u1Var3.F.b(new a());
                u1 u1Var4 = this.f27353h0;
                if (u1Var4 != null) {
                    if (u1Var4 != null) {
                        u1Var4.D.setViewPager(u1Var4.F);
                        u1 u1Var5 = this.f27353h0;
                        if (u1Var5 != null) {
                            u1Var5.D.setOnTabClickListener(new a1.g(this, 6));
                            for (final int i11 = 0; i11 < 2; i11++) {
                                u1 u1Var6 = this.f27353h0;
                                if (u1Var6 != null) {
                                    u1Var6.D.f10563a.getChildAt(i11).setOnTouchListener(new View.OnTouchListener() { // from class: p9.u0
                                        @Override // android.view.View.OnTouchListener
                                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                                            int i12 = v0.f27352i0;
                                            v0 this$0 = v0.this;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            if (!aj.t.U()) {
                                                u1 u1Var7 = this$0.f27353h0;
                                                if (u1Var7 != null) {
                                                    u1Var7.F.setCurrentItem(i11);
                                                    return true;
                                                }
                                                Intrinsics.k("binding");
                                                throw null;
                                            }
                                            return true;
                                        }
                                    });
                                } else {
                                    Intrinsics.k("binding");
                                    throw null;
                                }
                            }
                            i.c cVar = (i.c) f0();
                            u1 u1Var7 = this.f27353h0;
                            if (u1Var7 != null) {
                                cVar.setSupportActionBar(u1Var7.E);
                                i.a supportActionBar = cVar.getSupportActionBar();
                                if (supportActionBar != null) {
                                    supportActionBar.m(true);
                                }
                                u1 u1Var8 = this.f27353h0;
                                if (u1Var8 != null) {
                                    return u1Var8.f15082e;
                                }
                                Intrinsics.k("binding");
                                throw null;
                            }
                            Intrinsics.k("binding");
                            throw null;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return false;
        }
        androidx.fragment.app.v s10 = s();
        if (s10 != null) {
            s10.setResult(0);
        }
        androidx.fragment.app.v s11 = s();
        if (s11 != null) {
            s11.finish();
        }
        return true;
    }

    /* compiled from: CardTabFragment.kt */
    /* loaded from: classes.dex */
    public static final class a implements ViewPager.i {
        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void a(int i10) {
            u1 u1Var = v0.this.f27353h0;
            if (u1Var != null) {
                u1Var.C.setExpanded(true);
            } else {
                Intrinsics.k("binding");
                throw null;
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void k(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void i(float f10, int i10, int i11) {
        }
    }
}
