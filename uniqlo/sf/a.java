package sf;

import android.app.Activity;
import android.app.Application;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.google.firebase.inappmessaging.model.MessageType;
import com.uniqlo.sg.catalogue.R;
import eg.g;
import eg.h;
import eg.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mp.t;
import qf.o;
import r6.j;
import uf.f;
import uf.j;
import uf.l;
import uf.m;
import uf.n;
import uf.p;
import xf.d;

/* compiled from: FirebaseInAppMessagingDisplay.java */
/* loaded from: classes2.dex */
public final class a extends l {

    /* renamed from: a, reason: collision with root package name */
    public final o f30758a;

    /* renamed from: b, reason: collision with root package name */
    public final Map<String, wr.a<n>> f30759b;

    /* renamed from: c, reason: collision with root package name */
    public final f f30760c;

    /* renamed from: d, reason: collision with root package name */
    public final p f30761d;

    /* renamed from: e, reason: collision with root package name */
    public final p f30762e;

    /* renamed from: f, reason: collision with root package name */
    public final j f30763f;

    /* renamed from: i, reason: collision with root package name */
    public final uf.a f30764i;

    /* renamed from: p, reason: collision with root package name */
    public final Application f30765p;

    /* renamed from: q, reason: collision with root package name */
    public final uf.d f30766q;

    /* renamed from: r, reason: collision with root package name */
    public i f30767r;

    /* renamed from: s, reason: collision with root package name */
    public qf.p f30768s;

    /* renamed from: t, reason: collision with root package name */
    public String f30769t;

    /* compiled from: FirebaseInAppMessagingDisplay.java */
    /* renamed from: sf.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class RunnableC0429a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f30770a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ vf.c f30771b;

        public RunnableC0429a(Activity activity, vf.c cVar) {
            this.f30770a = activity;
            this.f30771b = cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x00c6, code lost:
        
            if (r5 != false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00d8, code lost:
        
            r6 = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00d6, code lost:
        
            if (r5 != false) goto L48;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            g a10;
            boolean z10;
            boolean z11;
            boolean z12;
            View.OnClickListener onClickListener;
            a aVar = a.this;
            if (aVar.f30767r != null) {
                Activity activity = this.f30770a;
                sf.b bVar = new sf.b(aVar, activity);
                HashMap hashMap = new HashMap();
                i iVar = aVar.f30767r;
                ArrayList arrayList = new ArrayList();
                int i10 = b.f30773a[iVar.f12937a.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 4) {
                                arrayList.add(new eg.a(null, null));
                            } else {
                                eg.f fVar = (eg.f) iVar;
                                arrayList.add(fVar.f12930g);
                                arrayList.add(fVar.h);
                            }
                        } else {
                            arrayList.add(((h) iVar).f12936e);
                        }
                    } else {
                        arrayList.add(((eg.j) iVar).f12943g);
                    }
                } else {
                    arrayList.add(((eg.c) iVar).f12921g);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    eg.a aVar2 = (eg.a) it.next();
                    if (aVar2 != null && !TextUtils.isEmpty(aVar2.f12911a)) {
                        onClickListener = new c(aVar, aVar2, activity);
                    } else {
                        t.D("No action url found for action. Treating as dismiss.");
                        onClickListener = bVar;
                    }
                    hashMap.put(aVar2, onClickListener);
                }
                vf.c cVar = this.f30771b;
                ViewTreeObserver.OnGlobalLayoutListener f10 = cVar.f(hashMap, bVar);
                if (f10 != null) {
                    cVar.d().getViewTreeObserver().addOnGlobalLayoutListener(f10);
                }
                i iVar2 = aVar.f30767r;
                if (iVar2.f12937a == MessageType.CARD) {
                    eg.f fVar2 = (eg.f) iVar2;
                    int i11 = aVar.f30765p.getResources().getConfiguration().orientation;
                    a10 = fVar2.f12931i;
                    g gVar = fVar2.f12932j;
                    if (i11 == 1) {
                        if (a10 != null && !TextUtils.isEmpty(a10.f12933a)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    } else if (gVar != null && !TextUtils.isEmpty(gVar.f12933a)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                } else {
                    a10 = iVar2.a();
                }
                d dVar = new d(aVar, cVar, activity, f10);
                if (a10 != null && !TextUtils.isEmpty(a10.f12933a)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    String str = a10.f12933a;
                    f fVar3 = aVar.f30760c;
                    fVar3.getClass();
                    t.x("Starting Downloading Image : " + str);
                    j.a aVar3 = new j.a();
                    j.b bVar2 = new j.b("image/*");
                    if (aVar3.f29066a) {
                        aVar3.f29066a = false;
                        HashMap hashMap2 = new HashMap(aVar3.f29067b.size());
                        for (Map.Entry<String, List<r6.i>> entry : aVar3.f29067b.entrySet()) {
                            hashMap2.put(entry.getKey(), new ArrayList(entry.getValue()));
                        }
                        aVar3.f29067b = hashMap2;
                    }
                    List<r6.i> list = aVar3.f29067b.get("Accept");
                    if (list == null) {
                        list = new ArrayList<>();
                        aVar3.f29067b.put("Accept", list);
                    }
                    list.add(bVar2);
                    aVar3.f29066a = true;
                    com.bumptech.glide.i k10 = fVar3.f32512a.q(new r6.g(str, new r6.j(aVar3.f29067b))).k(k6.b.PREFER_ARGB_8888);
                    f.b bVar3 = new f.b(k10);
                    k10.G(new m(aVar.f30767r, aVar.f30768s));
                    bVar3.f32516b = activity.getClass().getSimpleName();
                    bVar3.a();
                    k10.t(R.drawable.image_placeholder);
                    t.x("Downloading Image Placeholder : 2131231324");
                    ImageView d5 = cVar.d();
                    t.x("Downloading Image Callback : " + dVar);
                    dVar.f32514d = d5;
                    k10.K(dVar);
                    bVar3.f32515a = dVar;
                    bVar3.a();
                    return;
                }
                dVar.l();
            }
        }
    }

    /* compiled from: FirebaseInAppMessagingDisplay.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30773a;

        static {
            int[] iArr = new int[MessageType.values().length];
            f30773a = iArr;
            try {
                iArr[MessageType.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30773a[MessageType.MODAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30773a[MessageType.IMAGE_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30773a[MessageType.CARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public a(o oVar, Map<String, wr.a<n>> map, f fVar, p pVar, p pVar2, uf.j jVar, Application application, uf.a aVar, uf.d dVar) {
        this.f30758a = oVar;
        this.f30759b = map;
        this.f30760c = fVar;
        this.f30761d = pVar;
        this.f30762e = pVar2;
        this.f30763f = jVar;
        this.f30765p = application;
        this.f30764i = aVar;
        this.f30766q = dVar;
    }

    public final void a(Activity activity) {
        boolean isShown;
        vf.c cVar = this.f30763f.f32524a;
        boolean z10 = false;
        if (cVar == null) {
            isShown = false;
        } else {
            isShown = cVar.e().isShown();
        }
        if (isShown) {
            f fVar = this.f30760c;
            Class<?> cls = activity.getClass();
            fVar.getClass();
            String simpleName = cls.getSimpleName();
            synchronized (simpleName) {
                if (fVar.f32513b.containsKey(simpleName)) {
                    for (e7.c cVar2 : (Set) fVar.f32513b.get(simpleName)) {
                        if (cVar2 != null) {
                            fVar.f32512a.o(cVar2);
                        }
                    }
                }
            }
            uf.j jVar = this.f30763f;
            vf.c cVar3 = jVar.f32524a;
            if (cVar3 != null) {
                z10 = cVar3.e().isShown();
            }
            if (z10) {
                ((WindowManager) activity.getSystemService("window")).removeViewImmediate(jVar.f32524a.e());
                jVar.f32524a = null;
            }
            p pVar = this.f30761d;
            CountDownTimer countDownTimer = pVar.f32539a;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                pVar.f32539a = null;
            }
            p pVar2 = this.f30762e;
            CountDownTimer countDownTimer2 = pVar2.f32539a;
            if (countDownTimer2 != null) {
                countDownTimer2.cancel();
                pVar2.f32539a = null;
            }
        }
    }

    public final void b(@NonNull Activity activity) {
        String str;
        vf.a aVar;
        i iVar = this.f30767r;
        if (iVar != null && !this.f30758a.f28471d) {
            if (iVar.f12937a.equals(MessageType.UNSUPPORTED)) {
                t.C("The message being triggered is not supported by this version of the sdk.");
                return;
            }
            MessageType messageType = this.f30767r.f12937a;
            if (this.f30765p.getResources().getConfiguration().orientation == 1) {
                int i10 = d.a.f35669a[messageType.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 == 4) {
                                str = "BANNER_PORTRAIT";
                            }
                            str = null;
                        } else {
                            str = "IMAGE_ONLY_PORTRAIT";
                        }
                    } else {
                        str = "CARD_PORTRAIT";
                    }
                } else {
                    str = "MODAL_PORTRAIT";
                }
            } else {
                int i11 = d.a.f35669a[messageType.ordinal()];
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 4) {
                                str = "BANNER_LANDSCAPE";
                            }
                            str = null;
                        } else {
                            str = "IMAGE_ONLY_LANDSCAPE";
                        }
                    } else {
                        str = "CARD_LANDSCAPE";
                    }
                } else {
                    str = "MODAL_LANDSCAPE";
                }
            }
            n nVar = this.f30759b.get(str).get();
            int i12 = b.f30773a[this.f30767r.f12937a.ordinal()];
            uf.a aVar2 = this.f30764i;
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        if (i12 != 4) {
                            t.C("No bindings found for this message type");
                            return;
                        }
                        aVar = new wf.e(new xf.j(this.f30767r, nVar, aVar2.f32505a)).f34221g.get();
                    } else {
                        aVar = new wf.e(new xf.j(this.f30767r, nVar, aVar2.f32505a)).f34218d.get();
                    }
                } else {
                    aVar = new wf.e(new xf.j(this.f30767r, nVar, aVar2.f32505a)).f34219e.get();
                }
            } else {
                aVar = new wf.e(new xf.j(this.f30767r, nVar, aVar2.f32505a)).f34220f.get();
            }
            activity.findViewById(android.R.id.content).post(new RunnableC0429a(activity, aVar));
            return;
        }
        t.C("No active message found to render");
    }

    @Override // uf.l, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        String str = this.f30769t;
        o oVar = this.f30758a;
        if (str != null && str.equals(activity.getLocalClassName())) {
            t.D("Unbinding from activity: " + activity.getLocalClassName());
            oVar.getClass();
            t.E("Removing display event component");
            oVar.f28472e = null;
            a(activity);
            this.f30769t = null;
        }
        ag.i iVar = oVar.f28469b;
        iVar.f893b.clear();
        iVar.f896e.clear();
        iVar.f895d.clear();
        iVar.f894c.clear();
        super.onActivityPaused(activity);
    }

    @Override // uf.l, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        super.onActivityResumed(activity);
        String str = this.f30769t;
        if (str == null || !str.equals(activity.getLocalClassName())) {
            t.D("Binding to activity: " + activity.getLocalClassName());
            i2.g gVar = new i2.g(5, this, activity);
            o oVar = this.f30758a;
            oVar.getClass();
            t.E("Setting display event component");
            oVar.f28472e = gVar;
            this.f30769t = activity.getLocalClassName();
        }
        if (this.f30767r != null) {
            b(activity);
        }
    }
}
