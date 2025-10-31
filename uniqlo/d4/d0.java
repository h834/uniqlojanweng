package d4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: TsPayloadReader.java */
/* loaded from: classes.dex */
public interface d0 {

    /* compiled from: TsPayloadReader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f11480a;

        /* renamed from: b, reason: collision with root package name */
        public final byte[] f11481b;

        public a(String str, byte[] bArr) {
            this.f11480a = str;
            this.f11481b = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final String f11482a;

        /* renamed from: b, reason: collision with root package name */
        public final List<a> f11483b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f11484c;

        public b(int i10, String str, ArrayList arrayList, byte[] bArr) {
            List<a> unmodifiableList;
            this.f11482a = str;
            if (arrayList == null) {
                unmodifiableList = Collections.emptyList();
            } else {
                unmodifiableList = Collections.unmodifiableList(arrayList);
            }
            this.f11483b = unmodifiableList;
            this.f11484c = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* loaded from: classes.dex */
    public interface c {
        d0 a(int i10, b bVar);
    }

    /* compiled from: TsPayloadReader.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final String f11485a;

        /* renamed from: b, reason: collision with root package name */
        public final int f11486b;

        /* renamed from: c, reason: collision with root package name */
        public final int f11487c;

        /* renamed from: d, reason: collision with root package name */
        public int f11488d;

        /* renamed from: e, reason: collision with root package name */
        public String f11489e;

        public d(int i10, int i11) {
            this(Integer.MIN_VALUE, i10, i11);
        }

        public final void a() {
            int i10;
            int i11 = this.f11488d;
            if (i11 == Integer.MIN_VALUE) {
                i10 = this.f11486b;
            } else {
                i10 = i11 + this.f11487c;
            }
            this.f11488d = i10;
            this.f11489e = this.f11485a + this.f11488d;
        }

        public final void b() {
            if (this.f11488d != Integer.MIN_VALUE) {
            } else {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public d(int i10, int i11, int i12) {
            String str;
            if (i10 != Integer.MIN_VALUE) {
                str = i10 + "/";
            } else {
                str = "";
            }
            this.f11485a = str;
            this.f11486b = i11;
            this.f11487c = i12;
            this.f11488d = Integer.MIN_VALUE;
            this.f11489e = "";
        }
    }

    void a(int i10, d2.q qVar);

    void b(d2.v vVar, b3.p pVar, d dVar);

    void c();
}
