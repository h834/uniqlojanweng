package com.uniqlo.ja.catalogue.view.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import as.b;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.uniqlo.ja.catalogue.view.widget.SimilarProductHorizontalScrollView;
import com.uniqlo.sg.catalogue.R;
import ep.n;
import h1.g;
import h1.v;
import ij.tb;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import ms.j;
import org.jetbrains.annotations.NotNull;
import v0.k0;
import xl.j1;
import zr.b0;
import zr.o;
import zr.p;
import zr.q;
import zr.z;

/* compiled from: SimilarProductHorizontalScrollView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class SimilarProductHorizontalScrollView extends HorizontalScrollView {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f11137f = 0;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final yr.d f11138a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f11139b;

    /* renamed from: c, reason: collision with root package name */
    public a f11140c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public List<j1> f11141d;

    /* renamed from: e, reason: collision with root package name */
    public b f11142e;

    /* compiled from: SimilarProductHorizontalScrollView.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void g(@NotNull j1 j1Var);

        void m(@NotNull j1 j1Var);
    }

    /* compiled from: SimilarProductHorizontalScrollView.kt */
    /* loaded from: classes2.dex */
    public interface b {
        void a(boolean z10);
    }

    /* compiled from: Comparisons.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t7, T t10) {
            return bs.a.a(Integer.valueOf(((j1.c) t7).f35956f), Integer.valueOf(((j1.c) t10).f35956f));
        }
    }

    /* compiled from: SimilarProductHorizontalScrollView.kt */
    /* loaded from: classes2.dex */
    public static final class d extends j implements Function1<View, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<Integer> f11143a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(as.b bVar) {
            super(1);
            this.f11143a = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(View view) {
            View view2 = view;
            Intrinsics.checkNotNullParameter(view2, "view");
            this.f11143a.add(Integer.valueOf(view2.getMeasuredHeight()));
            return Unit.f21786a;
        }
    }

    /* compiled from: SimilarProductHorizontalScrollView.kt */
    /* loaded from: classes2.dex */
    public static final class e extends j implements Function0<LinearLayout> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f11144a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.f11144a = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.f11144a);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            linearLayout.setOrientation(0);
            return linearLayout;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimilarProductHorizontalScrollView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11138a = yr.e.a(new e(context));
        addView(getLinearLayout());
        this.f11139b = true;
        this.f11141d = b0.f39229a;
    }

    public static List b(j1 j1Var) {
        return z.G(new c(), p.e(j1Var.f35936f, j1Var.f35937g, j1Var.h));
    }

    public static ArrayList c(List list, List list2) {
        List list3 = list;
        ArrayList arrayList = new ArrayList(q.i(list3));
        int i10 = 0;
        for (Object obj : list3) {
            int i11 = i10 + 1;
            if (i10 >= 0) {
                arrayList.add(new Pair(list2.get(i10), (TextView) obj));
                i10 = i11;
            } else {
                p.h();
                throw null;
            }
        }
        return arrayList;
    }

    private final LinearLayout getLinearLayout() {
        return (LinearLayout) this.f11138a.getValue();
    }

    public final void a(int[] iArr, int i10) {
        for (int i11 : iArr) {
            d(new int[]{i11}, new n(i10));
        }
    }

    public final void d(int[] iArr, Function1<? super View, Unit> function1) {
        int childCount = getLinearLayout().getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getLinearLayout().getChildAt(i10);
            if (childAt instanceof ViewGroup) {
                for (int i11 : iArr) {
                    View childAt2 = ((ViewGroup) childAt).getChildAt(i11);
                    Intrinsics.checkNotNullExpressionValue(childAt2, "getChildAt(...)");
                    function1.invoke(childAt2);
                }
            }
        }
    }

    public final int e(int... iArr) {
        Comparable comparable;
        as.b bVar = new as.b();
        d(Arrays.copyOf(iArr, iArr.length), new d(bVar));
        as.b a10 = o.a(bVar);
        Intrinsics.checkNotNullParameter(a10, "<this>");
        b.a aVar = (b.a) a10.listIterator(0);
        if (!aVar.hasNext()) {
            comparable = null;
        } else {
            Comparable comparable2 = (Comparable) aVar.next();
            while (aVar.hasNext()) {
                Comparable comparable3 = (Comparable) aVar.next();
                if (comparable2.compareTo(comparable3) < 0) {
                    comparable2 = comparable3;
                }
            }
            comparable = comparable2;
        }
        Integer num = (Integer) comparable;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public final void f(TextView textView, j1.c cVar, boolean z10, boolean z11, int i10) {
        int i11;
        String str = cVar.f35953c;
        if (z10 && z11) {
            textView.setText(str);
            Context context = getContext();
            if (!cVar.f35954d && i10 != 0) {
                i11 = R.color.primary_white;
            } else {
                i11 = R.color.tertiary_gray_050;
            }
            textView.setBackground(j0.a.getDrawable(context, i11));
            s0.i(textView);
        } else {
            s0.g(textView);
        }
        if (Intrinsics.a(str, getContext().getString(R.string.text_similar_products_list_column_empty))) {
            textView.setGravity(17);
        }
    }

    public final a getOnClickSimilarProductListener() {
        return this.f11140c;
    }

    public final b getOnScrollListener() {
        return this.f11142e;
    }

    @NotNull
    public final List<j1> getProducts() {
        return this.f11141d;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x00c5 A[LOOP:0: B:7:0x00bf->B:9:0x00c5, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int getSimilarProductsCellsMeasuredWidth() {
        ArrayList arrayList;
        Iterable g4;
        Iterator it;
        Object obj;
        LinearLayout linearLayout = getLinearLayout();
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        List e10 = us.p.e(new k0(linearLayout));
        Intrinsics.checkNotNullParameter(e10, "<this>");
        int i10 = 0;
        if (e10 instanceof Collection) {
            List list = e10;
            int size = list.size() - 1;
            if (size <= 0) {
                g4 = b0.f39229a;
            } else if (size == 1) {
                Intrinsics.checkNotNullParameter(e10, "<this>");
                if (e10 instanceof List) {
                    obj = z.A(e10);
                } else {
                    Iterator it2 = e10.iterator();
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        while (it2.hasNext()) {
                            next = it2.next();
                        }
                        obj = next;
                    } else {
                        throw new NoSuchElementException("Collection is empty.");
                    }
                }
                g4 = o.b(obj);
            } else {
                arrayList = new ArrayList(size);
                if (e10 instanceof List) {
                    if (e10 instanceof RandomAccess) {
                        int size2 = list.size();
                        for (int i11 = 1; i11 < size2; i11++) {
                            arrayList.add(e10.get(i11));
                        }
                    } else {
                        ListIterator listIterator = e10.listIterator(1);
                        while (listIterator.hasNext()) {
                            arrayList.add(listIterator.next());
                        }
                    }
                    g4 = arrayList;
                }
            }
            it = g4.iterator();
            while (it.hasNext()) {
                i10 += ((View) it.next()).getMeasuredWidth();
            }
            return i10;
        }
        arrayList = new ArrayList();
        int i12 = 0;
        for (Object obj2 : e10) {
            if (i12 >= 1) {
                arrayList.add(obj2);
            } else {
                i12++;
            }
        }
        g4 = p.g(arrayList);
        it = g4.iterator();
        while (it.hasNext()) {
        }
        return i10;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        a(new int[]{4}, e(4));
        a(new int[]{5, 8}, e(5, 8));
        a(new int[]{6, 9}, e(6, 9));
        a(new int[]{7, 10}, e(7, 10));
    }

    @Override // android.view.View
    public final void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        boolean z10 = false;
        View childAt = getLinearLayout().getChildAt(0);
        childAt.setTranslationX(i10);
        childAt.setTranslationZ(1.0f);
        b bVar = this.f11142e;
        if (bVar != null) {
            if (i10 == getChildAt(0).getWidth() - getWidth()) {
                z10 = true;
            }
            bVar.a(z10);
        }
    }

    public final void setBffVersion2(boolean z10) {
        this.f11139b = z10;
    }

    public final void setOnClickSimilarProductListener(a aVar) {
        this.f11140c = aVar;
    }

    public final void setOnScrollListener(b bVar) {
        this.f11142e = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setProducts(@NotNull List<j1> value) {
        int i10;
        float f10;
        String str;
        boolean z10;
        Object obj;
        j1 j1Var;
        boolean z11;
        boolean z12;
        j1.c cVar;
        boolean z13;
        Object[] objArr;
        int i11;
        Object[] objArr2;
        Intrinsics.checkNotNullParameter(value, "value");
        this.f11141d = value;
        if (getLinearLayout().getChildCount() != 0) {
            return;
        }
        boolean z14 = false;
        int i12 = 0;
        for (Object obj2 : this.f11141d) {
            int i13 = i12 + 1;
            if (i12 >= 0) {
                j1 j1Var2 = (j1) obj2;
                LayoutInflater from = LayoutInflater.from(getContext());
                int i14 = tb.T;
                DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
                final tb tbVar = (tb) v.Y(from, R.layout.cell_product_item_similar_product_the_product_you_are_viewing, this, z14, null);
                tbVar.o0(j1Var2);
                tbVar.C.setChipList(j1Var2.f35939j);
                tbVar.n0(this.f11140c);
                TextView textView = tbVar.E;
                Context context = textView.getContext();
                Locale US = Locale.US;
                Intrinsics.checkNotNullExpressionValue(US, "US");
                String upperCase = j1Var2.f35942m.toUpperCase(US);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                switch (upperCase.hashCode()) {
                    case 76214:
                        if (upperCase.equals("MEN")) {
                            i10 = R.string.text_men;
                            break;
                        }
                        break;
                    case 2030806:
                        if (upperCase.equals("BABY")) {
                            i10 = R.string.text_baby;
                            break;
                        }
                        break;
                    case 2306669:
                        if (upperCase.equals("KIDS")) {
                            i10 = R.string.text_kids;
                            break;
                        }
                        break;
                    case 82776030:
                        if (upperCase.equals("WOMEN")) {
                            i10 = R.string.text_women;
                            break;
                        }
                        break;
                }
                i10 = R.string.text_unisex;
                String string = context.getString(i10);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                textView.setText(string + j1Var2.f35950v);
                tbVar.N.setText(j1Var2.f35943n);
                PriceView productPrice = tbVar.O;
                Intrinsics.checkNotNullExpressionValue(productPrice, "productPrice");
                SalesPriceSummary salesPriceSummary = j1Var2.f35944o;
                if (salesPriceSummary != null) {
                    f10 = salesPriceSummary.getPrice();
                } else {
                    f10 = 0.0f;
                }
                float f11 = f10;
                if (salesPriceSummary == null || (str = salesPriceSummary.getCurrency()) == null) {
                    str = "";
                }
                String str2 = str;
                Boolean bool = Boolean.FALSE;
                PriceView.d(productPrice, f11, str2, null, null, bool, false, 60);
                tbVar.P.setText(j1Var2.f35946q);
                tbVar.F.a(j1Var2.f35945p, Boolean.TRUE, bool);
                boolean z15 = this.f11139b;
                CheckBox checkBox = tbVar.D;
                if (z15) {
                    checkBox.setChecked(z14);
                }
                checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: ep.l
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
                        int i15 = SimilarProductHorizontalScrollView.f11137f;
                        SimilarProductHorizontalScrollView this$0 = SimilarProductHorizontalScrollView.this;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        tb this_with = tbVar;
                        Intrinsics.checkNotNullParameter(this_with, "$this_with");
                        if (this$0.f11139b) {
                            this_with.D.setChecked(false);
                        }
                    }
                });
                Iterator<T> it = this.f11141d.iterator();
                while (true) {
                    z10 = true;
                    if (it.hasNext()) {
                        obj = it.next();
                        if (((j1) obj).f35947r == j1.b.VIEWING) {
                            objArr2 = true;
                        } else {
                            objArr2 = z14 ? 1 : 0;
                        }
                        if (objArr2 != false) {
                        }
                    } else {
                        obj = null;
                    }
                }
                j1 j1Var3 = (j1) obj;
                if (j1Var3 == null) {
                    return;
                }
                TextView[] textViewArr = new TextView[3];
                textViewArr[z14 ? 1 : 0] = tbVar.H;
                textViewArr[1] = tbVar.J;
                textViewArr[2] = tbVar.L;
                Iterator it2 = c(p.e(textViewArr), b(j1Var3)).iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    j1.c cVar2 = (j1.c) pair.f21784a;
                    TextView textView2 = (TextView) pair.f21785b;
                    textView2.setText(cVar2.f35952b);
                    if (i12 == 0 && !cVar2.f35957g && cVar2.f35955e) {
                        objArr = true;
                    } else {
                        objArr = z14 ? 1 : 0;
                    }
                    if (objArr != false) {
                        i11 = z14 ? 1 : 0;
                    } else {
                        i11 = 8;
                    }
                    textView2.setVisibility(i11);
                }
                List b9 = b(j1Var2);
                TextView[] textViewArr2 = new TextView[3];
                textViewArr2[z14 ? 1 : 0] = tbVar.G;
                textViewArr2[1] = tbVar.I;
                textViewArr2[2] = tbVar.K;
                Iterator it3 = c(p.e(textViewArr2), b9).iterator();
                while (it3.hasNext()) {
                    Pair pair2 = (Pair) it3.next();
                    j1.c cVar3 = (j1.c) pair2.f21784a;
                    TextView textView3 = (TextView) pair2.f21785b;
                    String str3 = cVar3.f35951a;
                    j1.c cVar4 = j1Var3.f35936f;
                    if (cVar4.a(str3)) {
                        if (j1Var3.a()) {
                            cVar = new j1.c(null, null, null, false, false, 0, 63);
                        } else {
                            cVar = cVar3;
                        }
                        if (!j1Var3.a()) {
                            z13 = !Intrinsics.a(cVar4.f35953c, "-");
                        } else if (i12 == 0) {
                            z13 = true;
                        } else {
                            z13 = z14;
                        }
                        j1Var = j1Var3;
                        f(textView3, cVar, z13, cVar4.f35955e, i12);
                    } else {
                        j1Var = j1Var3;
                        j1.c cVar5 = j1Var.f35937g;
                        String str4 = cVar3.f35951a;
                        if (cVar5.a(str4)) {
                            if (j1Var.a()) {
                                cVar3 = new j1.c(null, null, null, false, false, 0, 63);
                            }
                            j1.c cVar6 = cVar3;
                            if (!j1Var.a()) {
                                z12 = !Intrinsics.a(cVar5.f35953c, "-");
                            } else if (i12 == 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            f(textView3, cVar6, z12, cVar5.f35955e, i12);
                        } else {
                            j1.c cVar7 = j1Var.h;
                            if (cVar7.a(str4)) {
                                if (j1Var.a()) {
                                    cVar3 = new j1.c(null, null, null, false, false, 0, 63);
                                }
                                j1.c cVar8 = cVar3;
                                if (!j1Var.a()) {
                                    z11 = !Intrinsics.a(cVar7.f35953c, "-");
                                } else if (i12 == 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                f(textView3, cVar8, z11, cVar7.f35955e, i12);
                            }
                        }
                    }
                    j1Var3 = j1Var;
                    z14 = false;
                }
                ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}}, new int[]{j0.a.getColor(getContext(), R.color.similar_product_ripple_effect)});
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                tbVar.Q.setForeground(new RippleDrawable(colorStateList, new ep.o(context2, i12, value.size() - 1), null));
                if (j1Var2.f35947r != j1.b.SIMILAR_PRODUCT) {
                    z10 = false;
                }
                View view = tbVar.f15082e;
                if (!z10) {
                    view.setOnTouchListener(new View.OnTouchListener() { // from class: ep.m
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view2, MotionEvent motionEvent) {
                            int i15 = SimilarProductHorizontalScrollView.f11137f;
                            SimilarProductHorizontalScrollView this$0 = SimilarProductHorizontalScrollView.this;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            this$0.performClick();
                            return true;
                        }
                    });
                }
                getLinearLayout().addView(view);
                z14 = false;
                i12 = i13;
            } else {
                p.h();
                throw null;
            }
        }
    }
}
