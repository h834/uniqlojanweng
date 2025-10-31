package a4;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import c2.a;
import d2.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* compiled from: TtmlSubtitle.java */
/* loaded from: classes.dex */
public final class g implements u3.d {

    /* renamed from: a, reason: collision with root package name */
    public final d f309a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f310b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<String, f> f311c;

    /* renamed from: d, reason: collision with root package name */
    public final Map<String, e> f312d;

    /* renamed from: e, reason: collision with root package name */
    public final Map<String, String> f313e;

    public g(d dVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.f309a = dVar;
        this.f312d = hashMap2;
        this.f313e = hashMap3;
        this.f311c = Collections.unmodifiableMap(hashMap);
        TreeSet<Long> treeSet = new TreeSet<>();
        int i10 = 0;
        dVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i10] = it.next().longValue();
            i10++;
        }
        this.f310b = jArr;
    }

    @Override // u3.d
    public final int d(long j10) {
        long[] jArr = this.f310b;
        int b9 = y.b(jArr, j10, false);
        if (b9 >= jArr.length) {
            return -1;
        }
        return b9;
    }

    @Override // u3.d
    public final long e(int i10) {
        return this.f310b[i10];
    }

    @Override // u3.d
    public final List<c2.a> h(long j10) {
        Map<String, f> map = this.f311c;
        Map<String, e> map2 = this.f312d;
        d dVar = this.f309a;
        dVar.getClass();
        ArrayList arrayList = new ArrayList();
        dVar.g(j10, dVar.h, arrayList);
        TreeMap treeMap = new TreeMap();
        dVar.i(j10, false, dVar.h, treeMap);
        dVar.h(j10, map, map2, dVar.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = this.f313e.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                e eVar = map2.get(pair.first);
                eVar.getClass();
                a.C0081a c0081a = new a.C0081a();
                c0081a.f7044b = decodeByteArray;
                c0081a.h = eVar.f283b;
                c0081a.f7050i = 0;
                c0081a.f7047e = eVar.f284c;
                c0081a.f7048f = 0;
                c0081a.f7049g = eVar.f286e;
                c0081a.f7053l = eVar.f287f;
                c0081a.f7054m = eVar.f288g;
                c0081a.f7057p = eVar.f290j;
                arrayList2.add(c0081a.a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            e eVar2 = map2.get(entry.getKey());
            eVar2.getClass();
            a.C0081a c0081a2 = (a.C0081a) entry.getValue();
            CharSequence charSequence = c0081a2.f7043a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (a aVar : (a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), (CharSequence) "");
            }
            for (int i10 = 0; i10 < spannableStringBuilder.length(); i10++) {
                if (spannableStringBuilder.charAt(i10) == ' ') {
                    int i11 = i10 + 1;
                    int i12 = i11;
                    while (i12 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i12) == ' ') {
                        i12++;
                    }
                    int i13 = i12 - i11;
                    if (i13 > 0) {
                        spannableStringBuilder.delete(i10, i13 + i10);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i14 = 0; i14 < spannableStringBuilder.length() - 1; i14++) {
                if (spannableStringBuilder.charAt(i14) == '\n') {
                    int i15 = i14 + 1;
                    if (spannableStringBuilder.charAt(i15) == ' ') {
                        spannableStringBuilder.delete(i15, i14 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i16 = 0; i16 < spannableStringBuilder.length() - 1; i16++) {
                if (spannableStringBuilder.charAt(i16) == ' ') {
                    int i17 = i16 + 1;
                    if (spannableStringBuilder.charAt(i17) == '\n') {
                        spannableStringBuilder.delete(i16, i17);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            c0081a2.f7047e = eVar2.f284c;
            c0081a2.f7048f = eVar2.f285d;
            c0081a2.f7049g = eVar2.f286e;
            c0081a2.h = eVar2.f283b;
            c0081a2.f7053l = eVar2.f287f;
            c0081a2.f7052k = eVar2.f289i;
            c0081a2.f7051j = eVar2.h;
            c0081a2.f7057p = eVar2.f290j;
            arrayList2.add(c0081a2.a());
        }
        return arrayList2;
    }

    @Override // u3.d
    public final int i() {
        return this.f310b.length;
    }
}
