package a4;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import c2.a;
import d2.k;
import d2.y;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import mp.t;

/* compiled from: TtmlNode.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f270a;

    /* renamed from: b, reason: collision with root package name */
    public final String f271b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f272c;

    /* renamed from: d, reason: collision with root package name */
    public final long f273d;

    /* renamed from: e, reason: collision with root package name */
    public final long f274e;

    /* renamed from: f, reason: collision with root package name */
    public final f f275f;

    /* renamed from: g, reason: collision with root package name */
    public final String[] f276g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final String f277i;

    /* renamed from: j, reason: collision with root package name */
    public final d f278j;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap<String, Integer> f279k;

    /* renamed from: l, reason: collision with root package name */
    public final HashMap<String, Integer> f280l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f281m;

    public d(String str, String str2, long j10, long j11, f fVar, String[] strArr, String str3, String str4, d dVar) {
        boolean z10;
        this.f270a = str;
        this.f271b = str2;
        this.f277i = str4;
        this.f275f = fVar;
        this.f276g = strArr;
        if (str2 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f272c = z10;
        this.f273d = j10;
        this.f274e = j11;
        str3.getClass();
        this.h = str3;
        this.f278j = dVar;
        this.f279k = new HashMap<>();
        this.f280l = new HashMap<>();
    }

    public static d a(String str) {
        return new d(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            a.C0081a c0081a = new a.C0081a();
            c0081a.f7043a = new SpannableStringBuilder();
            treeMap.put(str, c0081a);
        }
        CharSequence charSequence = ((a.C0081a) treeMap.get(str)).f7043a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final d b(int i10) {
        ArrayList arrayList = this.f281m;
        if (arrayList != null) {
            return (d) arrayList.get(i10);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.f281m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet<Long> treeSet, boolean z10) {
        boolean z11;
        String str = this.f270a;
        boolean equals = "p".equals(str);
        boolean equals2 = "div".equals(str);
        if (z10 || equals || (equals2 && this.f277i != null)) {
            long j10 = this.f273d;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
            long j11 = this.f274e;
            if (j11 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j11));
            }
        }
        if (this.f281m == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f281m.size(); i10++) {
            d dVar = (d) this.f281m.get(i10);
            if (!z10 && !equals) {
                z11 = false;
            } else {
                z11 = true;
            }
            dVar.d(treeSet, z11);
        }
    }

    public final boolean f(long j10) {
        long j11 = this.f273d;
        long j12 = this.f274e;
        if ((j11 == -9223372036854775807L && j12 == -9223372036854775807L) || ((j11 <= j10 && j12 == -9223372036854775807L) || ((j11 == -9223372036854775807L && j10 < j12) || (j11 <= j10 && j10 < j12)))) {
            return true;
        }
        return false;
    }

    public final void g(long j10, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j10) && "div".equals(this.f270a) && (str2 = this.f277i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i10 = 0; i10 < c(); i10++) {
            b(i10).g(j10, str, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0258 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0224  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(long j10, Map map, Map map2, String str, TreeMap treeMap) {
        String str2;
        int i10;
        char c10;
        char c11;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        d dVar;
        boolean z12;
        int i13;
        int i14;
        f H;
        boolean z13;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        if (!f(j10)) {
            return;
        }
        String str3 = this.h;
        if ("".equals(str3)) {
            str2 = str;
        } else {
            str2 = str3;
        }
        for (Map.Entry<String, Integer> entry : this.f280l.entrySet()) {
            String key = entry.getKey();
            HashMap<String, Integer> hashMap = this.f279k;
            if (hashMap.containsKey(key)) {
                i10 = hashMap.get(key).intValue();
            } else {
                i10 = 0;
            }
            int intValue = entry.getValue().intValue();
            if (i10 != intValue) {
                a.C0081a c0081a = (a.C0081a) treeMap.get(key);
                c0081a.getClass();
                e eVar = (e) map2.get(str2);
                eVar.getClass();
                f H2 = t.H(this.f275f, this.f276g, map);
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c0081a.f7043a;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    c0081a.f7043a = spannableStringBuilder;
                }
                if (H2 != null) {
                    int i20 = H2.h;
                    int i21 = -1;
                    int i22 = 1;
                    if (i20 == -1 && H2.f298i == -1) {
                        i11 = -1;
                    } else {
                        if (i20 == 1) {
                            c10 = 1;
                        } else {
                            c10 = 0;
                        }
                        if (H2.f298i == 1) {
                            c11 = 2;
                        } else {
                            c11 = 0;
                        }
                        i11 = c10 | c11;
                    }
                    if (i11 != -1) {
                        int i23 = H2.h;
                        if (i23 == -1) {
                            if (H2.f298i != -1) {
                                i22 = 1;
                            }
                            i12 = 33;
                            spannableStringBuilder.setSpan(new StyleSpan(i21), i10, intValue, 33);
                        }
                        if (i23 == i22) {
                            i18 = i22;
                        } else {
                            i18 = 0;
                        }
                        if (H2.f298i == i22) {
                            i19 = 2;
                        } else {
                            i19 = 0;
                        }
                        i21 = i19 | i18;
                        i12 = 33;
                        spannableStringBuilder.setSpan(new StyleSpan(i21), i10, intValue, 33);
                    } else {
                        i12 = 33;
                    }
                    if (H2.f296f == 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        spannableStringBuilder.setSpan(new StrikethroughSpan(), i10, intValue, i12);
                    }
                    if (H2.f297g == 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i10, intValue, i12);
                    }
                    if (H2.f293c) {
                        if (H2.f293c) {
                            fe.b.h(spannableStringBuilder, new ForegroundColorSpan(H2.f292b), i10, intValue);
                        } else {
                            throw new IllegalStateException("Font color has not been defined.");
                        }
                    }
                    if (H2.f295e) {
                        if (H2.f295e) {
                            fe.b.h(spannableStringBuilder, new BackgroundColorSpan(H2.f294d), i10, intValue);
                        } else {
                            throw new IllegalStateException("Background color has not been defined.");
                        }
                    }
                    if (H2.f291a != null) {
                        fe.b.h(spannableStringBuilder, new TypefaceSpan(H2.f291a), i10, intValue);
                    }
                    b bVar = H2.f307r;
                    if (bVar != null) {
                        int i24 = bVar.f252a;
                        if (i24 == -1) {
                            int i25 = eVar.f290j;
                            if (i25 != 2 && i25 != 1) {
                                i17 = 1;
                            } else {
                                i17 = 3;
                            }
                            i24 = i17;
                            i16 = 1;
                        } else {
                            i16 = bVar.f253b;
                        }
                        int i26 = bVar.f254c;
                        if (i26 == -2) {
                            i26 = 1;
                        }
                        fe.b.h(spannableStringBuilder, new c2.f(i24, i16, i26), i10, intValue);
                    }
                    int i27 = H2.f302m;
                    if (i27 != 2) {
                        if (i27 == 3 || i27 == 4) {
                            spannableStringBuilder.setSpan(new a(), i10, intValue, 33);
                        }
                    } else {
                        d dVar2 = this.f278j;
                        while (true) {
                            if (dVar2 != null) {
                                f H3 = t.H(dVar2.f275f, dVar2.f276g, map);
                                if (H3 != null && H3.f302m == 1) {
                                    break;
                                } else {
                                    dVar2 = dVar2.f278j;
                                }
                            } else {
                                dVar2 = null;
                                break;
                            }
                        }
                        if (dVar2 != null) {
                            ArrayDeque arrayDeque = new ArrayDeque();
                            arrayDeque.push(dVar2);
                            while (true) {
                                if (!arrayDeque.isEmpty()) {
                                    d dVar3 = (d) arrayDeque.pop();
                                    f H4 = t.H(dVar3.f275f, dVar3.f276g, map);
                                    if (H4 != null && H4.f302m == 3) {
                                        dVar = dVar3;
                                        break;
                                    }
                                    for (int c12 = dVar3.c() - 1; c12 >= 0; c12--) {
                                        arrayDeque.push(dVar3.b(c12));
                                    }
                                } else {
                                    dVar = null;
                                    break;
                                }
                            }
                            if (dVar != null) {
                                if (dVar.c() == 1) {
                                    z12 = false;
                                    if (dVar.b(0).f271b != null) {
                                        String str4 = dVar.b(0).f271b;
                                        int i28 = y.f11361a;
                                        f H5 = t.H(dVar.f275f, dVar.f276g, map);
                                        if (H5 != null) {
                                            i14 = H5.f303n;
                                            i13 = -1;
                                        } else {
                                            i13 = -1;
                                            i14 = -1;
                                        }
                                        if (i14 == i13 && (H = t.H(dVar2.f275f, dVar2.f276g, map)) != null) {
                                            i14 = H.f303n;
                                        }
                                        spannableStringBuilder.setSpan(new c2.e(str4, i14), i10, intValue, 33);
                                        if (H2.f306q == 1) {
                                            z13 = true;
                                        } else {
                                            z13 = z12;
                                        }
                                        if (z13) {
                                            fe.b.h(spannableStringBuilder, new c2.c(), i10, intValue);
                                        }
                                        i15 = H2.f299j;
                                        if (i15 != 1) {
                                            if (i15 != 2) {
                                                if (i15 == 3) {
                                                    fe.b.h(spannableStringBuilder, new RelativeSizeSpan(H2.f300k / 100.0f), i10, intValue);
                                                }
                                            } else {
                                                fe.b.h(spannableStringBuilder, new RelativeSizeSpan(H2.f300k), i10, intValue);
                                            }
                                        } else {
                                            fe.b.h(spannableStringBuilder, new AbsoluteSizeSpan((int) H2.f300k, true), i10, intValue);
                                        }
                                        if ("p".equals(this.f270a)) {
                                            float f10 = H2.f308s;
                                            if (f10 != Float.MAX_VALUE) {
                                                c0081a.f7058q = (f10 * (-90.0f)) / 100.0f;
                                            }
                                            Layout.Alignment alignment = H2.f304o;
                                            if (alignment != null) {
                                                c0081a.f7045c = alignment;
                                            }
                                            Layout.Alignment alignment2 = H2.f305p;
                                            if (alignment2 != null) {
                                                c0081a.f7046d = alignment2;
                                            }
                                        }
                                    }
                                } else {
                                    z12 = false;
                                }
                                k.e("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                if (H2.f306q == 1) {
                                }
                                if (z13) {
                                }
                                i15 = H2.f299j;
                                if (i15 != 1) {
                                }
                                if ("p".equals(this.f270a)) {
                                }
                            }
                        }
                    }
                    z12 = false;
                    if (H2.f306q == 1) {
                    }
                    if (z13) {
                    }
                    i15 = H2.f299j;
                    if (i15 != 1) {
                    }
                    if ("p".equals(this.f270a)) {
                    }
                } else {
                    continue;
                }
            }
        }
        for (int i29 = 0; i29 < c(); i29++) {
            b(i29).h(j10, map, map2, str2, treeMap);
        }
    }

    public final void i(long j10, boolean z10, String str, TreeMap treeMap) {
        String str2;
        boolean z11;
        HashMap<String, Integer> hashMap = this.f279k;
        hashMap.clear();
        HashMap<String, Integer> hashMap2 = this.f280l;
        hashMap2.clear();
        String str3 = this.f270a;
        if ("metadata".equals(str3)) {
            return;
        }
        String str4 = this.h;
        if ("".equals(str4)) {
            str2 = str;
        } else {
            str2 = str4;
        }
        if (this.f272c && z10) {
            SpannableStringBuilder e10 = e(str2, treeMap);
            String str5 = this.f271b;
            str5.getClass();
            e10.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str3) && z10) {
            e(str2, treeMap).append('\n');
            return;
        }
        if (f(j10)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((a.C0081a) entry.getValue()).f7043a;
                charSequence.getClass();
                hashMap.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean equals = "p".equals(str3);
            for (int i10 = 0; i10 < c(); i10++) {
                d b9 = b(i10);
                if (!z10 && !equals) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                b9.i(j10, z11, str2, treeMap);
            }
            if (equals) {
                SpannableStringBuilder e11 = e(str2, treeMap);
                int length = e11.length();
                do {
                    length--;
                    if (length < 0) {
                        break;
                    }
                } while (e11.charAt(length) == ' ');
                if (length >= 0 && e11.charAt(length) != '\n') {
                    e11.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((a.C0081a) entry2.getValue()).f7043a;
                charSequence2.getClass();
                hashMap2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
