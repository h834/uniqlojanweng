package dm;

import an.f2;
import an.o1;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import ar.a;
import em.e;
import em.g;
import gk.c0;
import hr.f0;
import hr.h0;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.l0;

/* compiled from: SearchContentsViewModel.kt */
/* loaded from: classes2.dex */
public final class q extends rj.a {

    @NotNull
    public final tr.b<String> A;

    @NotNull
    public final h1.n B;

    @NotNull
    public final h1.n C;

    @NotNull
    public final h1.q D;

    @NotNull
    public final h1.n E;

    @NotNull
    public final h1.n F;

    @NotNull
    public final tr.b<o1> G;

    @NotNull
    public final tr.b<o1> H;

    @NotNull
    public final tr.b<o1> I;

    @NotNull
    public final tr.b<e.c> J;

    @NotNull
    public final tr.b<e.d> K;

    @NotNull
    public final tr.b<e.b> L;

    @NotNull
    public final tr.b<e.a> M;

    @NotNull
    public final tr.b<em.g> N;

    @NotNull
    public final tr.b<o1> O;

    @NotNull
    public final tr.b<String> P;

    @NotNull
    public final h1.n Q;

    @NotNull
    public em.j R;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final dm.b f12073p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final hj.a f12074q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final wq.o f12075r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final h1.n f12076s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public String f12077t;

    @NotNull
    public final tr.b<Pair<im.e, String>> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<e.b> f12078v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<im.e, a>> f12079w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f12080x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, String>> f12081y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f12082z;

    /* compiled from: SearchContentsViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f12083a;

        /* renamed from: b, reason: collision with root package name */
        public final int f12084b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f12085c;

        /* renamed from: d, reason: collision with root package name */
        public final Integer f12086d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final List<em.a> f12087e;

        /* renamed from: f, reason: collision with root package name */
        public final String f12088f;

        /* renamed from: g, reason: collision with root package name */
        public final String f12089g;
        public final String h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(int i10, int i11, @NotNull String displayText, Integer num, @NotNull List<? extends em.a> nextCategories, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(displayText, "displayText");
            Intrinsics.checkNotNullParameter(nextCategories, "nextCategories");
            this.f12083a = i10;
            this.f12084b = i11;
            this.f12085c = displayText;
            this.f12086d = num;
            this.f12087e = nextCategories;
            this.f12088f = str;
            this.f12089g = str2;
            this.h = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f12083a == aVar.f12083a && this.f12084b == aVar.f12084b && Intrinsics.a(this.f12085c, aVar.f12085c) && Intrinsics.a(this.f12086d, aVar.f12086d) && Intrinsics.a(this.f12087e, aVar.f12087e) && Intrinsics.a(this.f12088f, aVar.f12088f) && Intrinsics.a(this.f12089g, aVar.f12089g) && Intrinsics.a(this.h, aVar.h)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int d5 = a0.a.d(this.f12085c, ag.x.c(this.f12084b, Integer.hashCode(this.f12083a) * 31, 31), 31);
            int i10 = 0;
            Integer num = this.f12086d;
            if (num == null) {
                hashCode = 0;
            } else {
                hashCode = num.hashCode();
            }
            int c10 = a2.p.c(this.f12087e, (d5 + hashCode) * 31, 31);
            String str = this.f12088f;
            if (str == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str.hashCode();
            }
            int i11 = (c10 + hashCode2) * 31;
            String str2 = this.f12089g;
            if (str2 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str2.hashCode();
            }
            int i12 = (i11 + hashCode3) * 31;
            String str3 = this.h;
            if (str3 != null) {
                i10 = str3.hashCode();
            }
            return i12 + i10;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ProductInfo(genderId=");
            sb2.append(this.f12083a);
            sb2.append(", classId=");
            sb2.append(this.f12084b);
            sb2.append(", displayText=");
            sb2.append(this.f12085c);
            sb2.append(", categoryId=");
            sb2.append(this.f12086d);
            sb2.append(", nextCategories=");
            sb2.append(this.f12087e);
            sb2.append(", genderName=");
            sb2.append(this.f12088f);
            sb2.append(", genderKey=");
            sb2.append(this.f12089g);
            sb2.append(", classKey=");
            return a0.a.n(sb2, this.h, ")");
        }
    }

    /* compiled from: SearchContentsViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12090a;

        static {
            int[] iArr = new int[em.i.values().length];
            try {
                iArr[em.i.KEYWORD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[em.i.FEATURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[em.i.CATEGORY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[em.i.NEWCATEGORY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12090a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(@NotNull dm.b useCase, @NotNull hj.a analyticsManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull f2 urls, @NotNull wq.o observeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        this.f12073p = useCase;
        this.f12074q = analyticsManager;
        this.f12075r = observeOnScheduler;
        this.f12076s = new h1.n(false);
        this.f12077t = "";
        this.u = androidx.activity.b.l("create(...)");
        this.f12078v = androidx.activity.b.l("create(...)");
        this.f12079w = androidx.activity.b.l("create(...)");
        this.f12080x = androidx.activity.b.l("create(...)");
        this.f12081y = androidx.activity.b.l("create(...)");
        this.f12082z = androidx.activity.b.l("create(...)");
        this.A = androidx.activity.b.l("create(...)");
        this.B = new h1.n(false);
        this.C = new h1.n(featureFlagsConfiguration.d1());
        this.D = new h1.q(0);
        this.E = new h1.n(false);
        this.F = new h1.n(false);
        this.G = androidx.activity.b.l("create(...)");
        this.H = androidx.activity.b.l("create(...)");
        this.I = androidx.activity.b.l("create(...)");
        this.J = androidx.activity.b.l("create(...)");
        this.K = androidx.activity.b.l("create(...)");
        this.L = androidx.activity.b.l("create(...)");
        this.M = androidx.activity.b.l("create(...)");
        this.N = androidx.activity.b.l("create(...)");
        this.O = androidx.activity.b.l("create(...)");
        this.P = androidx.activity.b.l("create(...)");
        this.Q = new h1.n(false);
        this.R = new em.j(l0.d());
    }

    @NotNull
    public static String y(@NotNull e.a categoryData) {
        boolean z10;
        String str;
        Intrinsics.checkNotNullParameter(categoryData, "categoryData");
        String f10 = categoryData.f();
        if (f10 != null && f10.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            String d5 = categoryData.d();
            if (d5 != null) {
                String upperCase = d5.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (upperCase != null) {
                    return upperCase;
                }
            }
            return "";
        }
        String d10 = categoryData.d();
        if (d10 != null) {
            str = d10.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(str, "toUpperCase(...)");
        } else {
            str = null;
        }
        return ag.x.h(str, " / ", categoryData.f());
    }

    @NotNull
    public final ir.f A() {
        this.F.s(true);
        dm.b bVar = this.f12073p;
        xq.b v4 = bVar.S3().r(this.f12075r).v(new t(this), ar.a.f6230e, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
        or.a.a(v4, this.f29715i);
        ir.s W2 = bVar.W2();
        s sVar = new s(this);
        W2.getClass();
        ir.f fVar = new ir.f(W2, sVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "doOnSuccess(...)");
        return fVar;
    }

    public final void B(@NotNull e.a suggestion, boolean z10) {
        int intValue;
        String str;
        Integer num;
        String str2;
        int i10;
        List<em.a> g4;
        String str3;
        String str4;
        int i11;
        g.a aVar;
        c0 c0Var;
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        Integer e10 = suggestion.e();
        if (e10 != null || (e10 = suggestion.b()) != null) {
            intValue = e10.intValue();
        } else {
            intValue = 0;
        }
        String f10 = suggestion.f();
        if (f10 == null && (f10 = suggestion.h()) == null) {
            str = "";
        } else {
            str = f10;
        }
        if (suggestion.e() != null) {
            num = suggestion.b();
        } else {
            num = null;
        }
        if (suggestion.e() != null) {
            str2 = suggestion.h();
        } else {
            str2 = null;
        }
        Integer c10 = suggestion.c();
        if (c10 != null) {
            i10 = c10.intValue();
        } else {
            i10 = 0;
        }
        if (z10) {
            g4 = this.R.a(c0.CATEGORY, suggestion.e());
        } else {
            g4 = suggestion.g();
        }
        List<em.a> list = g4;
        String y10 = y(suggestion);
        String str5 = suggestion.h;
        if (z10) {
            str3 = null;
        } else {
            str3 = str5;
        }
        String str6 = suggestion.f13301i;
        if (z10) {
            str4 = null;
        } else {
            str4 = str6;
        }
        String str7 = str2;
        Integer num2 = num;
        this.f12079w.c(new Pair<>(im.e.SuggestCategory, new a(i10, intValue, str, num, list, y10, str3, str4)));
        boolean z11 = false;
        this.f12076s.s(false);
        em.i iVar = em.i.CATEGORY;
        Integer c11 = suggestion.c();
        if (c11 != null) {
            i11 = c11.intValue();
        } else {
            i11 = 0;
        }
        Integer valueOf = Integer.valueOf(i11);
        String d5 = suggestion.d();
        if (d5 == null) {
            d5 = "";
        }
        g.a aVar2 = new g.a(valueOf, d5, str5);
        g.a aVar3 = new g.a(Integer.valueOf(intValue), str, str6);
        if (str7 != null) {
            aVar = new g.a(num2, str7, null);
        } else {
            aVar = null;
        }
        if (suggestion.e() != null) {
            z11 = true;
        }
        if (z11) {
            c0Var = c0.CATEGORY;
        } else {
            c0Var = c0.CLASS;
        }
        F(new em.g(iVar, (String) null, (String) null, 0L, aVar2, aVar3, aVar, c0Var.ordinal(), 29));
    }

    public final void C(@NotNull im.e kind, @NotNull String query) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(query, "query");
        this.f12077t = query;
        this.u.c(new Pair<>(kind, query));
    }

    public final void D(@NotNull CharSequence query) {
        boolean z10;
        Intrinsics.checkNotNullParameter(query, "query");
        String obj = query.toString();
        this.f12077t = obj;
        this.f12073p.y5(obj);
        h1.n nVar = this.B;
        if (this.f12077t.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        nVar.s(z10);
    }

    @NotNull
    public final f0 E() {
        h0 k42 = this.f12073p.k4();
        u uVar = new u(this);
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        k42.getClass();
        f0 f0Var = new f0(new hr.l(k42, uVar, iVar, hVar), v.f12095a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    public final void F(@NotNull em.g history) {
        Intrinsics.checkNotNullParameter(history, "history");
        this.f12073p.H4(history);
    }

    public final void x() {
        or.a.a(or.c.h(this.f12073p.b0(), null, null, new r(this), 3), this.f29715i);
    }

    @NotNull
    public final SpannableString z(@NotNull String itemTitle) {
        Intrinsics.checkNotNullParameter(itemTitle, "itemTitle");
        Locale locale = Locale.US;
        int x10 = kotlin.text.r.x(a2.p.k(locale, "US", itemTitle, locale, "toLowerCase(...)"), a2.p.k(locale, "US", this.f12077t, locale, "toLowerCase(...)"), 0, false, 6);
        int length = this.f12077t.length() + x10;
        if (x10 > -1) {
            SpannableString spannableString = new SpannableString(itemTitle);
            spannableString.setSpan(new TextAppearanceSpan(null, 1, -1, null, null), x10, length, 33);
            return spannableString;
        }
        return new SpannableString(itemTitle);
    }
}
