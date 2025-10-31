package zi;

import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;

/* compiled from: QueueITApiClient.java */
/* loaded from: classes2.dex */
public final class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f38429a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38430b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f38431c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f38432d;

    public f(h hVar, String str, String str2, int i10, String str3, String str4) {
        this.f38432d = hVar;
        this.f38429a = str;
        this.f38430b = str3;
        this.f38431c = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        boolean z11;
        v vVar;
        Uri parse;
        h hVar = this.f38432d;
        String str = hVar.f38436b.f38437a;
        String str2 = this.f38429a;
        if (str2 != null && str != null) {
            z10 = u.b(Uri.parse(str2), str);
        } else {
            z10 = false;
        }
        i iVar = hVar.f38436b;
        if (z10) {
            try {
                parse = u.a(Uri.parse(str2), iVar.f38437a);
            } catch (Exception e10) {
                e10.printStackTrace();
                parse = Uri.parse(str2);
            }
            str2 = parse.toString();
        }
        n nVar = n.this;
        nVar.getClass();
        String str3 = this.f38431c;
        if (str3 != null && !str3.isEmpty()) {
            z11 = true;
        } else {
            z11 = false;
        }
        Boolean valueOf = Boolean.valueOf(z11);
        if (str3 != null && !str3.isEmpty()) {
            Matcher matcher = n.f38451l.matcher(str3);
            if (matcher.find()) {
                String group = matcher.group(0);
                String str4 = "";
                if (group.length() > 0) {
                    str4 = group.replace("~rt_", "").replace("~", "");
                }
                vVar = v.valueOf(str4);
            } else {
                Log.e("QueueEngine", String.format("Waiting room status not found in the token: %s", str3));
                vVar = v.unknown;
            }
        } else {
            vVar = v.queue;
        }
        valueOf.booleanValue();
        t tVar = new t(str3, str2, this.f38430b, vVar);
        l lVar = (l) nVar.f38456e;
        lVar.getClass();
        v vVar2 = v.safetynet;
        androidx.datastore.preferences.protobuf.f fVar = lVar.f38445a;
        if (vVar == vVar2) {
            fVar.B(new n2.p(str3));
        } else if (vVar != v.disabled && vVar != v.afterevent && vVar != v.idle) {
            m mVar = lVar.f38447c;
            mVar.getClass();
            r rVar = mVar.f38449b;
            rVar.f38473b.D();
            new Handler().postDelayed(new q(rVar, tVar, lVar.f38446b), 0);
        } else {
            fVar.s(new lh.d(str3));
        }
        AtomicBoolean atomicBoolean = nVar.f38458g;
        atomicBoolean.set(false);
        atomicBoolean.set(false);
    }
}
