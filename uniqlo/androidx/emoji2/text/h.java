package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.NonNull;

/* compiled from: MetadataRepo.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final o1.b f3286a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final char[] f3287b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final a f3288c = new a(1024);

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final Typeface f3289d;

    /* compiled from: MetadataRepo.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final SparseArray<a> f3290a;

        /* renamed from: b, reason: collision with root package name */
        public n1.e f3291b;

        public a() {
            this(1);
        }

        public final void a(@NonNull n1.e eVar, int i10, int i11) {
            a aVar;
            int a10 = eVar.a(i10);
            SparseArray<a> sparseArray = this.f3290a;
            if (sparseArray == null) {
                aVar = null;
            } else {
                aVar = sparseArray.get(a10);
            }
            if (aVar == null) {
                aVar = new a();
                sparseArray.put(eVar.a(i10), aVar);
            }
            if (i11 > i10) {
                aVar.a(eVar, i10 + 1, i11);
            } else {
                aVar.f3291b = eVar;
            }
        }

        public a(int i10) {
            this.f3290a = new SparseArray<>(i10);
        }
    }

    public h(@NonNull Typeface typeface, @NonNull o1.b bVar) {
        int i10;
        int i11;
        int i12;
        boolean z10;
        this.f3289d = typeface;
        this.f3286a = bVar;
        int a10 = bVar.a(6);
        if (a10 != 0) {
            int i13 = a10 + bVar.f25535a;
            i10 = bVar.f25536b.getInt(bVar.f25536b.getInt(i13) + i13);
        } else {
            i10 = 0;
        }
        this.f3287b = new char[i10 * 2];
        int a11 = bVar.a(6);
        if (a11 != 0) {
            int i14 = a11 + bVar.f25535a;
            i11 = bVar.f25536b.getInt(bVar.f25536b.getInt(i14) + i14);
        } else {
            i11 = 0;
        }
        for (int i15 = 0; i15 < i11; i15++) {
            n1.e eVar = new n1.e(this, i15);
            o1.a c10 = eVar.c();
            int a12 = c10.a(4);
            if (a12 != 0) {
                i12 = c10.f25536b.getInt(a12 + c10.f25535a);
            } else {
                i12 = 0;
            }
            Character.toChars(i12, this.f3287b, i15 * 2);
            if (eVar.b() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            u0.g.a("invalid metadata codepoint length", z10);
            this.f3288c.a(eVar, 0, eVar.b() - 1);
        }
    }
}
