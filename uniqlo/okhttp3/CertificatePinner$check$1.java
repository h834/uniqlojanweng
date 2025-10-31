package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import ms.j;
import okhttp3.internal.tls.CertificateChainCleaner;
import zr.q;

/* compiled from: CertificatePinner.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CertificatePinner$check$1 extends j implements Function0<List<? extends X509Certificate>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CertificatePinner f25951a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<Certificate> f25952b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f25953c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CertificatePinner$check$1(CertificatePinner certificatePinner, List<? extends Certificate> list, String str) {
        super(0);
        this.f25951a = certificatePinner;
        this.f25952b = list;
        this.f25953c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<? extends X509Certificate> invoke() {
        List<Certificate> a10;
        CertificateChainCleaner certificateChainCleaner = this.f25951a.f25949b;
        List<Certificate> list = this.f25952b;
        if (certificateChainCleaner == null) {
            a10 = null;
        } else {
            a10 = certificateChainCleaner.a(this.f25953c, list);
        }
        if (a10 != null) {
            list = a10;
        }
        List<Certificate> list2 = list;
        ArrayList arrayList = new ArrayList(q.i(list2));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add((X509Certificate) ((Certificate) it.next()));
        }
        return arrayList;
    }
}
