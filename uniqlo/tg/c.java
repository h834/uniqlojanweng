package tg;

import a7.g;
import android.content.Context;
import android.content.res.Resources;
import java.net.URI;
import yg.h;

/* compiled from: FirebasePerfNetworkValidator.java */
/* loaded from: classes2.dex */
public final class c extends e {

    /* renamed from: c, reason: collision with root package name */
    public static final rg.a f31694c = rg.a.d();

    /* renamed from: a, reason: collision with root package name */
    public final h f31695a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f31696b;

    public c(h hVar, Context context) {
        this.f31696b = context;
        this.f31695a = hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    @Override // tg.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        boolean isEmpty;
        URI create;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        h hVar = this.f31695a;
        String d02 = hVar.d0();
        if (d02 == null) {
            isEmpty = true;
        } else {
            isEmpty = d02.trim().isEmpty();
        }
        rg.a aVar = f31694c;
        if (isEmpty) {
            aVar.f("URL is missing:" + hVar.d0());
            return false;
        }
        String d03 = hVar.d0();
        h.d dVar = null;
        if (d03 != null) {
            try {
                create = URI.create(d03);
            } catch (IllegalArgumentException | IllegalStateException e10) {
                aVar.g("getResultUrl throws exception %s", e10.getMessage());
            }
            if (create != null) {
                aVar.f("URL cannot be parsed");
                return false;
            }
            Context context = this.f31696b;
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("firebase_performance_whitelisted_domains", "array", context.getPackageName());
            if (identifier != 0) {
                rg.a.d().a("Detected domain allowlist, only allowlisted domains will be measured.");
                if (g.f345c == null) {
                    g.f345c = resources.getStringArray(identifier);
                }
                String host = create.getHost();
                if (host != null) {
                    for (String str : g.f345c) {
                        if (!host.contains(str)) {
                        }
                    }
                    z10 = false;
                    if (z10) {
                        aVar.f("URL fails allowlist rule: " + create);
                        return false;
                    }
                    String host2 = create.getHost();
                    if (host2 != null && !host2.trim().isEmpty() && host2.length() <= 255) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        aVar.f("URL host is null or invalid");
                        return false;
                    }
                    String scheme = create.getScheme();
                    if (scheme == null || (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme))) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (!z12) {
                        aVar.f("URL scheme is null or invalid");
                        return false;
                    }
                    if (create.getUserInfo() == null) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!z13) {
                        aVar.f("URL user info is null");
                        return false;
                    }
                    int port = create.getPort();
                    if (port != -1 && port <= 0) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    if (!z14) {
                        aVar.f("URL port is less than or equal to 0");
                        return false;
                    }
                    if (hVar.f0()) {
                        dVar = hVar.V();
                    }
                    if (dVar != null && dVar != h.d.HTTP_METHOD_UNKNOWN) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (!z15) {
                        aVar.f("HTTP Method is null or invalid: " + hVar.V());
                        return false;
                    }
                    if (hVar.g0()) {
                        if (hVar.W() > 0) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        if (!z20) {
                            aVar.f("HTTP ResponseCode is a negative value:" + hVar.W());
                            return false;
                        }
                    }
                    if (hVar.h0()) {
                        if (hVar.Y() >= 0) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        if (!z19) {
                            aVar.f("Request Payload is a negative value:" + hVar.Y());
                            return false;
                        }
                    }
                    if (hVar.i0()) {
                        if (hVar.Z() >= 0) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (!z18) {
                            aVar.f("Response Payload is a negative value:" + hVar.Z());
                            return false;
                        }
                    }
                    if (hVar.e0() && hVar.T() > 0) {
                        if (hVar.j0()) {
                            if (hVar.a0() >= 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            if (!z17) {
                                aVar.f("Time to complete the request is a negative value:" + hVar.a0());
                                return false;
                            }
                        }
                        if (hVar.l0()) {
                            if (hVar.c0() >= 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (!z16) {
                                aVar.f("Time from the start of the request to the start of the response is null or a negative value:" + hVar.c0());
                                return false;
                            }
                        }
                        if (hVar.k0() && hVar.b0() > 0) {
                            if (hVar.g0()) {
                                return true;
                            }
                            aVar.f("Did not receive a HTTP Response Code");
                            return false;
                        }
                        aVar.f("Time from the start of the request to the end of the response is null, negative or zero:" + hVar.b0());
                        return false;
                    }
                    aVar.f("Start time of the request is null, or zero, or a negative value:" + hVar.T());
                    return false;
                }
            }
            z10 = true;
            if (z10) {
            }
        }
        create = null;
        if (create != null) {
        }
    }
}
