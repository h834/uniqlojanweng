package mp;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import np.a2;
import np.k2;

/* compiled from: Codec.java */
/* loaded from: classes2.dex */
public interface h extends j, p {

    /* compiled from: Codec.java */
    /* loaded from: classes2.dex */
    public static final class a implements h {
        @Override // mp.j, mp.p
        public final String a() {
            return "gzip";
        }

        @Override // mp.p
        public final InputStream b(k2.a aVar) {
            return new GZIPInputStream(aVar);
        }

        @Override // mp.j
        public final OutputStream c(a2.a aVar) {
            return new GZIPOutputStream(aVar);
        }
    }

    /* compiled from: Codec.java */
    /* loaded from: classes2.dex */
    public static final class b implements h {

        /* renamed from: a, reason: collision with root package name */
        public static final b f23495a = new b();

        @Override // mp.j, mp.p
        public final String a() {
            return "identity";
        }

        @Override // mp.p
        public final InputStream b(k2.a aVar) {
            return aVar;
        }

        @Override // mp.j
        public final OutputStream c(a2.a aVar) {
            return aVar;
        }
    }
}
