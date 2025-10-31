package ho;

import a2.p;
import an.i;
import an.o1;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import hj.j;
import hr.h0;
import ij.jk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import wl.h2;
import zr.q;

/* compiled from: SimpleMessageBottomSheetDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class g extends com.google.android.material.bottomsheet.c implements ie0 {

    @NotNull
    public static final a B0;
    public static final /* synthetic */ ts.h<Object>[] C0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f16122v0;

    /* renamed from: w0, reason: collision with root package name */
    public hj.a f16123w0;

    /* renamed from: x0, reason: collision with root package name */
    public j f16124x0;

    /* renamed from: z0, reason: collision with root package name */
    public h2 f16126z0;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final i f16125y0 = an.j.a(this);

    @NotNull
    public final xq.a A0 = new xq.a();

    /* compiled from: SimpleMessageBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static g a(@NotNull String message, int i10, int i11, @NotNull String tags, String str) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(tags, "tags");
            g gVar = new g();
            Bundle bundle = new Bundle();
            bundle.putInt("title", i10);
            bundle.putString("message", message);
            bundle.putInt("buttonTitle", i11);
            bundle.putString("category", str);
            bundle.putString("tag", tags);
            gVar.k0(bundle);
            return gVar;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SimpleMessageBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class b {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b ACCESS_RESTRICTION = new b("ACCESS_RESTRICTION", 0, "AccessRestriction", "AccessRestrictionDialog", "OKButton");

        @NotNull
        private final String category;

        @NotNull
        private final String displayLabel;

        @NotNull
        private final String okLabel;

        private static final /* synthetic */ b[] $values() {
            return new b[]{ACCESS_RESTRICTION};
        }

        static {
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private b(String str, int i10, String str2, String str3, String str4) {
            this.category = str2;
            this.displayLabel = str3;
            this.okLabel = str4;
        }

        @NotNull
        public static fs.a<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        @NotNull
        public final String getCategory() {
            return this.category;
        }

        @NotNull
        public final String getDisplayLabel() {
            return this.displayLabel;
        }

        @NotNull
        public final String getOkLabel() {
            return this.okLabel;
        }
    }

    /* compiled from: SimpleMessageBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class c extends BottomSheetBehavior.d {
        public c() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void b(@NotNull View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (f10 < -0.01f) {
                g.this.s0();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void c(@NotNull View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }
    }

    /* compiled from: SimpleMessageBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<o1, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = g.B0;
            g gVar = g.this;
            b B0 = gVar.B0();
            if (B0 != null) {
                hj.a aVar2 = gVar.f16123w0;
                if (aVar2 != null) {
                    hj.a.b(aVar2, B0.getCategory(), "Click", B0.getOkLabel(), 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                } else {
                    Intrinsics.k("analyticsManager");
                    throw null;
                }
            }
            if (gVar.B0() == b.ACCESS_RESTRICTION) {
                j jVar = gVar.f16124x0;
                if (jVar != null) {
                    j.t(jVar, "access_restriction", "click_button", "product_detail", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                } else {
                    Intrinsics.k("firebaseAnalyticsManager");
                    throw null;
                }
            }
            gVar.s0();
            return Unit.f21786a;
        }
    }

    static {
        l lVar = new l(g.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/DialogSimpleMessageBottomSheetBinding;");
        z.f23717a.getClass();
        C0 = new ts.h[]{lVar};
        B0 = new a();
    }

    public final jk A0() {
        return (jk) this.f16125y0.a(this, C0[0]);
    }

    public final b B0() {
        b[] values = b.values();
        int length = values.length;
        int i10 = 0;
        while (true) {
            String str = null;
            if (i10 >= length) {
                return null;
            }
            b bVar = values[i10];
            String category = bVar.getCategory();
            Bundle bundle = this.f3302i;
            if (bundle != null) {
                str = bundle.getString("category");
            }
            if (Intrinsics.a(category, str)) {
                return bVar;
            }
            i10++;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f16122v0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f16126z0 = (h2) p.d(h02, "requireParentFragment(...)", h02, bVar, h2.class);
            b B02 = B0();
            if (B02 != null) {
                hj.a aVar = this.f16123w0;
                if (aVar != null) {
                    hj.a.b(aVar, B02.getCategory(), "Display", B02.getDisplayLabel(), 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                    return;
                } else {
                    Intrinsics.k("analyticsManager");
                    throw null;
                }
            }
            return;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void O() {
        this.A0.d();
        super.O();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void X() {
        com.google.android.material.bottomsheet.b bVar;
        FrameLayout frameLayout;
        super.X();
        Dialog dialog = this.f3505q0;
        if (dialog instanceof com.google.android.material.bottomsheet.b) {
            bVar = (com.google.android.material.bottomsheet.b) dialog;
        } else {
            bVar = null;
        }
        if (bVar != null && (frameLayout = (FrameLayout) bVar.findViewById(R.id.design_bottom_sheet)) != null) {
            BottomSheetBehavior D = BottomSheetBehavior.D(frameLayout);
            Intrinsics.checkNotNullExpressionValue(D, "from(...)");
            D.K(3);
            D.x(new c());
        }
    }

    @Override // androidx.fragment.app.n, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        h2 h2Var = this.f16126z0;
        String str = null;
        if (h2Var != null) {
            Bundle bundle = this.f3302i;
            if (bundle != null) {
                str = bundle.getString("tag");
            }
            if (str != null) {
                h2Var.f34519e.c(str);
                return;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        Integer num;
        String str;
        Integer num2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(u());
        int i11 = jk.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        int i12 = 0;
        jk jkVar = (jk) v.Y(from, R.layout.dialog_simple_message_bottom_sheet, null, false, null);
        Intrinsics.checkNotNullExpressionValue(jkVar, "inflate(...)");
        this.f16125y0.b(this, C0[0], jkVar);
        jk A0 = A0();
        h2 h2Var = this.f16126z0;
        if (h2Var != null) {
            A0.n0(h2Var);
            jk A02 = A0();
            Context g0 = g0();
            Bundle bundle = this.f3302i;
            if (bundle != null) {
                num = Integer.valueOf(bundle.getInt("title"));
            } else {
                num = null;
            }
            if (num != null) {
                A02.E.setText(g0.getString(num.intValue()));
                jk A03 = A0();
                Bundle bundle2 = this.f3302i;
                if (bundle2 != null) {
                    str = bundle2.getString("message");
                } else {
                    str = null;
                }
                if (str != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    List L = r.L(str, new String[]{"\n"});
                    ArrayList arrayList = new ArrayList(q.i(L));
                    Iterator it = L.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((String) it.next()) + "\n");
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        int i13 = i12 + 1;
                        if (i12 >= 0) {
                            spannableStringBuilder.append((CharSequence) next);
                            if (zr.p.d(arrayList) != i12) {
                                spannableStringBuilder.append((CharSequence) "\n");
                                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(4, true), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                            }
                            i12 = i13;
                        } else {
                            zr.p.h();
                            throw null;
                        }
                    }
                    A03.C.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
                    jk A04 = A0();
                    Context g02 = g0();
                    Bundle bundle3 = this.f3302i;
                    if (bundle3 != null) {
                        num2 = Integer.valueOf(bundle3.getInt("buttonTitle"));
                    } else {
                        num2 = null;
                    }
                    if (num2 != null) {
                        A04.D.setText(g02.getString(num2.intValue()));
                        h2 h2Var2 = this.f16126z0;
                        if (h2Var2 != null) {
                            h0 r10 = h2Var2.f34518d.r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                            or.a.a(or.c.h(r10, null, null, new d(), 3), this.A0);
                            dialog.setContentView(A0().f15082e);
                            return;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    throw new IllegalStateException("Required value was null.".toString());
                }
                throw new IllegalStateException("Required value was null.".toString());
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
