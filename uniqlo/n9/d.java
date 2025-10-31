package n9;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import k9.s;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import kotlin.text.r;
import l9.g;
import org.jetbrains.annotations.NotNull;
import zr.q;

/* compiled from: Bank.kt */
/* loaded from: classes.dex */
public final class d implements l9.g {

    /* renamed from: a, reason: collision with root package name */
    public final s f24308a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24309b;

    /* renamed from: c, reason: collision with root package name */
    public final String f24310c;

    /* renamed from: d, reason: collision with root package name */
    public final String f24311d;

    /* renamed from: e, reason: collision with root package name */
    public final String f24312e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final yr.d f24313f = yr.e.a(new a());

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final yr.d f24314i = yr.e.a(new b());

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final yr.d f24315p = yr.e.a(new c());

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final yr.d f24316q = yr.e.a(new C0326d());

    /* compiled from: Bank.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<Boolean> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z10;
            if (d.this.f24308a == s.MEGABANK) {
                z10 = true;
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* compiled from: Bank.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function0<String> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String c10;
            String str = d.this.f24310c;
            if (str == null || (c10 = g.a.c(str)) == null) {
                return "";
            }
            return c10;
        }
    }

    /* compiled from: Bank.kt */
    /* loaded from: classes.dex */
    public static final class c extends ms.j implements Function0<String> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String c10;
            String d5;
            String str = d.this.f24311d;
            if (str == null || (c10 = g.a.c(str)) == null || (d5 = g.a.d(c10)) == null) {
                return "";
            }
            return d5;
        }
    }

    /* compiled from: Bank.kt */
    /* renamed from: n9.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0326d extends ms.j implements Function0<String> {
        public C0326d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String receiver;
            boolean z10;
            String str = d.this.f24311d;
            if (str == null || (receiver = g.a.c(str)) == null) {
                return "";
            }
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Map<String, String> map = l9.d.f22349a;
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                receiver = n.n(receiver, entry.getKey(), entry.getValue());
                arrayList.add(Unit.f21786a);
            }
            List<String> L = r.L(receiver, new String[]{"ッ"});
            ArrayList arrayList2 = new ArrayList(q.i(L));
            String str2 = "";
            for (String str3 : L) {
                if (str2.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    str2 = str3;
                } else {
                    char charAt = str3.charAt(0);
                    StringBuilder o10 = a0.a.o(str2);
                    if (charAt == 'c') {
                        charAt = 't';
                    }
                    o10.append(charAt + str3);
                    str2 = o10.toString();
                }
                arrayList2.add(Unit.f21786a);
            }
            if (str2 == null) {
                return "";
            }
            return str2;
        }
    }

    public d(s sVar, String str, String str2, String str3, String str4) {
        this.f24308a = sVar;
        this.f24309b = str;
        this.f24310c = str2;
        this.f24311d = str3;
        this.f24312e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f24308a == dVar.f24308a && Intrinsics.a(this.f24309b, dVar.f24309b) && Intrinsics.a(this.f24310c, dVar.f24310c) && Intrinsics.a(this.f24311d, dVar.f24311d) && Intrinsics.a(this.f24312e, dVar.f24312e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i10 = 0;
        s sVar = this.f24308a;
        if (sVar == null) {
            hashCode = 0;
        } else {
            hashCode = sVar.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f24309b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f24310c;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.f24311d;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f24312e;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return i14 + i10;
    }

    @Override // l9.g
    public final boolean k(@NotNull String str) {
        return g.a.a(str);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Bank(bankType=");
        sb2.append(this.f24308a);
        sb2.append(", bankCode=");
        sb2.append(this.f24309b);
        sb2.append(", bankName=");
        sb2.append(this.f24310c);
        sb2.append(", variant=");
        sb2.append(this.f24311d);
        sb2.append(", termsUrl=");
        return androidx.activity.b.h(sb2, this.f24312e, ')');
    }
}
