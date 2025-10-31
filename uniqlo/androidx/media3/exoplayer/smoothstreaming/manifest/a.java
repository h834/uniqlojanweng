package androidx.media3.exoplayer.smoothstreaming.manifest;

import a2.o;
import androidx.media3.common.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import s3.k;

/* compiled from: SsManifest.java */
/* loaded from: classes.dex */
public final class a implements r2.b<a> {

    /* renamed from: a, reason: collision with root package name */
    public final int f4952a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4953b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4954c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f4955d;

    /* renamed from: e, reason: collision with root package name */
    public final C0050a f4956e;

    /* renamed from: f, reason: collision with root package name */
    public final b[] f4957f;

    /* renamed from: g, reason: collision with root package name */
    public final long f4958g;
    public final long h;

    /* compiled from: SsManifest.java */
    /* renamed from: androidx.media3.exoplayer.smoothstreaming.manifest.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0050a {

        /* renamed from: a, reason: collision with root package name */
        public final UUID f4959a;

        /* renamed from: b, reason: collision with root package name */
        public final byte[] f4960b;

        /* renamed from: c, reason: collision with root package name */
        public final k[] f4961c;

        public C0050a(UUID uuid, byte[] bArr, k[] kVarArr) {
            this.f4959a = uuid;
            this.f4960b = bArr;
            this.f4961c = kVarArr;
        }
    }

    /* compiled from: SsManifest.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f4962a;

        /* renamed from: b, reason: collision with root package name */
        public final String f4963b;

        /* renamed from: c, reason: collision with root package name */
        public final long f4964c;

        /* renamed from: d, reason: collision with root package name */
        public final String f4965d;

        /* renamed from: e, reason: collision with root package name */
        public final int f4966e;

        /* renamed from: f, reason: collision with root package name */
        public final int f4967f;

        /* renamed from: g, reason: collision with root package name */
        public final int f4968g;
        public final int h;

        /* renamed from: i, reason: collision with root package name */
        public final String f4969i;

        /* renamed from: j, reason: collision with root package name */
        public final i[] f4970j;

        /* renamed from: k, reason: collision with root package name */
        public final int f4971k;

        /* renamed from: l, reason: collision with root package name */
        public final String f4972l;

        /* renamed from: m, reason: collision with root package name */
        public final String f4973m;

        /* renamed from: n, reason: collision with root package name */
        public final List<Long> f4974n;

        /* renamed from: o, reason: collision with root package name */
        public final long[] f4975o;

        /* renamed from: p, reason: collision with root package name */
        public final long f4976p;

        public b() {
            throw null;
        }

        public b(String str, String str2, int i10, String str3, long j10, String str4, int i11, int i12, int i13, int i14, String str5, i[] iVarArr, List<Long> list, long[] jArr, long j11) {
            this.f4972l = str;
            this.f4973m = str2;
            this.f4962a = i10;
            this.f4963b = str3;
            this.f4964c = j10;
            this.f4965d = str4;
            this.f4966e = i11;
            this.f4967f = i12;
            this.f4968g = i13;
            this.h = i14;
            this.f4969i = str5;
            this.f4970j = iVarArr;
            this.f4974n = list;
            this.f4975o = jArr;
            this.f4976p = j11;
            this.f4971k = list.size();
        }

        public final b a(i[] iVarArr) {
            return new b(this.f4972l, this.f4973m, this.f4962a, this.f4963b, this.f4964c, this.f4965d, this.f4966e, this.f4967f, this.f4968g, this.h, this.f4969i, iVarArr, this.f4974n, this.f4975o, this.f4976p);
        }

        public final long b(int i10) {
            if (i10 == this.f4971k - 1) {
                return this.f4976p;
            }
            long[] jArr = this.f4975o;
            return jArr[i10 + 1] - jArr[i10];
        }
    }

    public a(int i10, int i11, long j10, long j11, int i12, boolean z10, C0050a c0050a, b[] bVarArr) {
        this.f4952a = i10;
        this.f4953b = i11;
        this.f4958g = j10;
        this.h = j11;
        this.f4954c = i12;
        this.f4955d = z10;
        this.f4956e = c0050a;
        this.f4957f = bVarArr;
    }

    @Override // r2.b
    public final a a(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i10 = 0;
        while (i10 < arrayList.size()) {
            o oVar = (o) arrayList.get(i10);
            b bVar2 = this.f4957f[oVar.f166b];
            if (bVar2 != bVar && bVar != null) {
                arrayList2.add(bVar.a((i[]) arrayList3.toArray(new i[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.f4970j[oVar.f167c]);
            i10++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.a((i[]) arrayList3.toArray(new i[0])));
        }
        return new a(this.f4952a, this.f4953b, this.f4958g, this.h, this.f4954c, this.f4955d, this.f4956e, (b[]) arrayList2.toArray(new b[0]));
    }
}
