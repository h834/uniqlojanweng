package okhttp3;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import ms.j;
import zr.b0;

/* compiled from: Handshake.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Handshake$peerCertificates$2 extends j implements Function0<List<? extends Certificate>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0<List<Certificate>> f26024a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Handshake$peerCertificates$2(Function0<? extends List<? extends Certificate>> function0) {
        super(0);
        this.f26024a = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<? extends Certificate> invoke() {
        try {
            return this.f26024a.invoke();
        } catch (SSLPeerUnverifiedException unused) {
            return b0.f39229a;
        }
    }
}
