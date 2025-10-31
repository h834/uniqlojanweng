package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import okhttp3.internal.tls.CertificateChainCleaner;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.z;

/* compiled from: CertificatePinner.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CertificatePinner {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Companion f25946c = new Companion(0);

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final CertificatePinner f25947d = new CertificatePinner(z.R(new Builder().f25950a), null);

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Set<Pin> f25948a;

    /* renamed from: b, reason: collision with root package name */
    public final CertificateChainCleaner f25949b;

    /* compiled from: CertificatePinner.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final ArrayList f25950a = new ArrayList();
    }

    /* compiled from: CertificatePinner.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    /* compiled from: CertificatePinner.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Pin {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pin)) {
                return false;
            }
            Pin pin = (Pin) obj;
            pin.getClass();
            if (!Intrinsics.a(null, null)) {
                return false;
            }
            pin.getClass();
            if (!Intrinsics.a(null, null)) {
                return false;
            }
            pin.getClass();
            if (Intrinsics.a(null, null)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            throw null;
        }

        @NotNull
        public final String toString() {
            throw null;
        }
    }

    public CertificatePinner(@NotNull Set<Pin> pins, CertificateChainCleaner certificateChainCleaner) {
        Intrinsics.checkNotNullParameter(pins, "pins");
        this.f25948a = pins;
        this.f25949b = certificateChainCleaner;
    }

    public final void a(@NotNull String hostname, @NotNull List<? extends Certificate> peerCertificates) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(peerCertificates, "peerCertificates");
        b(hostname, new CertificatePinner$check$1(this, peerCertificates, hostname));
    }

    public final void b(@NotNull String hostname, @NotNull Function0<? extends List<? extends X509Certificate>> cleanedPeerCertificatesFn) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(cleanedPeerCertificatesFn, "cleanedPeerCertificatesFn");
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        b0 b0Var = b0.f39229a;
        Iterator<T> it = this.f25948a.iterator();
        if (!it.hasNext()) {
            b0Var.getClass();
            return;
        }
        ((Pin) it.next()).getClass();
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        n.p(null, "**.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CertificatePinner) {
            CertificatePinner certificatePinner = (CertificatePinner) obj;
            if (Intrinsics.a(certificatePinner.f25948a, this.f25948a) && Intrinsics.a(certificatePinner.f25949b, this.f25949b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (this.f25948a.hashCode() + 1517) * 41;
        CertificateChainCleaner certificateChainCleaner = this.f25949b;
        if (certificateChainCleaner != null) {
            i10 = certificateChainCleaner.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }
}
