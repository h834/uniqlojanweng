package okhttp3.internal.connection;

import java.security.cert.Certificate;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.internal.tls.CertificateChainCleaner;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RealConnection.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RealConnection$connectTls$1 extends j implements Function0<List<? extends Certificate>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CertificatePinner f26328a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Handshake f26329b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Address f26330c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealConnection$connectTls$1(CertificatePinner certificatePinner, Handshake handshake, Address address) {
        super(0);
        this.f26328a = certificatePinner;
        this.f26329b = handshake;
        this.f26330c = address;
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<? extends Certificate> invoke() {
        CertificateChainCleaner certificateChainCleaner = this.f26328a.f25949b;
        Intrinsics.c(certificateChainCleaner);
        return certificateChainCleaner.a(this.f26330c.f25896i.f26033d, this.f26329b.a());
    }
}
