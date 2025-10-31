package a1;

import ag.m;
import android.text.TextUtils;
import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplay;
import com.google.firebase.perf.config.RemoteConfigManager;
import eg.p;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mp.t;
import qf.o;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements OnSuccessListener, fq.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f120a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f121b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f120a = i10;
        this.f121b = obj;
    }

    @Override // fq.b
    public void accept(Object obj) {
        int i10 = this.f120a;
        Object obj2 = this.f121b;
        switch (i10) {
            case 0:
                o oVar = (o) obj2;
                p pVar = (p) obj;
                FirebaseInAppMessagingDisplay firebaseInAppMessagingDisplay = oVar.f28472e;
                if (firebaseInAppMessagingDisplay != null) {
                    eg.i iVar = pVar.f12948a;
                    String str = pVar.f12949b;
                    ag.j jVar = oVar.f28468a;
                    firebaseInAppMessagingDisplay.displayMessage(iVar, new m(jVar.f899a, jVar.f900b, jVar.f901c, jVar.f902d, jVar.f903e, jVar.f904f, jVar.f905g, iVar, str));
                    return;
                }
                return;
            default:
                ag.b bVar = (ag.b) obj2;
                bVar.getClass();
                HashSet hashSet = new HashSet();
                Iterator<E> it = ((rh.e) obj).J().iterator();
                while (it.hasNext()) {
                    for (qf.h hVar : ((qh.c) it.next()).M()) {
                        if (!TextUtils.isEmpty(hVar.G().H())) {
                            hashSet.add(hVar.G().H());
                        }
                    }
                }
                if (hashSet.size() > 50) {
                    t.E("Too many contextual triggers defined - limiting to 50");
                }
                t.z("Updating contextual triggers for the following analytics events: " + hashSet);
                bVar.f853c.a(hashSet);
                return;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        int i10 = this.f120a;
        Object obj2 = this.f121b;
        switch (i10) {
            case 0:
                Function1 tmp0 = (Function1) obj2;
                int i11 = HiddenActivity.f3059c;
                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                tmp0.invoke(obj);
                return;
            default:
                ((RemoteConfigManager) obj2).lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$0((Boolean) obj);
                return;
        }
    }
}
