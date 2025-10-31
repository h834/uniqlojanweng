package okhttp3.internal.tls;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasicCertificateChainCleaner.kt */
@Metadata
/* loaded from: classes2.dex */
public final class BasicCertificateChainCleaner extends CertificateChainCleaner {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final TrustRootIndex f26622b;

    /* compiled from: BasicCertificateChainCleaner.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    static {
        new Companion(0);
    }

    public BasicCertificateChainCleaner(@NotNull TrustRootIndex trustRootIndex) {
        Intrinsics.checkNotNullParameter(trustRootIndex, "trustRootIndex");
        this.f26622b = trustRootIndex;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[LOOP:1: B:8:0x0075->B:23:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0069 A[SYNTHETIC] */
    @Override // okhttp3.internal.tls.CertificateChainCleaner
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List a(@NotNull String hostname, @NotNull List chain) {
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(chain);
        ArrayList arrayList = new ArrayList();
        Object removeFirst = arrayDeque.removeFirst();
        Intrinsics.checkNotNullExpressionValue(removeFirst, "queue.removeFirst()");
        arrayList.add(removeFirst);
        int i10 = 0;
        boolean z12 = false;
        while (i10 < 9) {
            i10++;
            X509Certificate x509Certificate = (X509Certificate) arrayList.get(arrayList.size() - 1);
            X509Certificate a10 = this.f26622b.a(x509Certificate);
            if (a10 != null) {
                if (arrayList.size() > 1 || !Intrinsics.a(x509Certificate, a10)) {
                    arrayList.add(a10);
                }
                if (Intrinsics.a(a10.getIssuerDN(), a10.getSubjectDN())) {
                    try {
                        a10.verify(a10.getPublicKey());
                        z10 = true;
                    } catch (GeneralSecurityException unused) {
                        z10 = false;
                    }
                    if (!z10) {
                        return arrayList;
                    }
                    z12 = true;
                }
                z10 = false;
                if (!z10) {
                }
            } else {
                Iterator it = arrayDeque.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "queue.iterator()");
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next != null) {
                        X509Certificate x509Certificate2 = (X509Certificate) next;
                        if (Intrinsics.a(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN())) {
                            try {
                                x509Certificate.verify(x509Certificate2.getPublicKey());
                                z11 = true;
                            } catch (GeneralSecurityException unused2) {
                                z11 = false;
                            }
                            if (!z11) {
                                it.remove();
                                arrayList.add(x509Certificate2);
                            }
                        }
                        z11 = false;
                        if (!z11) {
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                    }
                }
                if (z12) {
                    return arrayList;
                }
                throw new SSLPeerUnverifiedException(Intrinsics.i(x509Certificate, "Failed to find a trusted cert that signed "));
            }
        }
        throw new SSLPeerUnverifiedException(Intrinsics.i(arrayList, "Certificate chain too long: "));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof BasicCertificateChainCleaner) && Intrinsics.a(((BasicCertificateChainCleaner) obj).f26622b, this.f26622b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f26622b.hashCode();
    }
}
