package z1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* compiled from: LocalBroadcastManager.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f37842f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static a f37843g;

    /* renamed from: a, reason: collision with root package name */
    public final Context f37844a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap<BroadcastReceiver, ArrayList<c>> f37845b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap<String, ArrayList<c>> f37846c = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList<b> f37847d = new ArrayList<>();

    /* renamed from: e, reason: collision with root package name */
    public final HandlerC0541a f37848e;

    /* compiled from: LocalBroadcastManager.java */
    /* renamed from: z1.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class HandlerC0541a extends Handler {
        public HandlerC0541a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int size;
            b[] bVarArr;
            if (message.what != 1) {
                super.handleMessage(message);
                return;
            }
            a aVar = a.this;
            while (true) {
                synchronized (aVar.f37845b) {
                    size = aVar.f37847d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    aVar.f37847d.toArray(bVarArr);
                    aVar.f37847d.clear();
                }
                for (int i10 = 0; i10 < size; i10++) {
                    b bVar = bVarArr[i10];
                    int size2 = bVar.f37851b.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        c cVar = bVar.f37851b.get(i11);
                        if (!cVar.f37855d) {
                            cVar.f37853b.onReceive(aVar.f37844a, bVar.f37850a);
                        }
                    }
                }
            }
        }
    }

    /* compiled from: LocalBroadcastManager.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final Intent f37850a;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList<c> f37851b;

        public b(Intent intent, ArrayList<c> arrayList) {
            this.f37850a = intent;
            this.f37851b = arrayList;
        }
    }

    /* compiled from: LocalBroadcastManager.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final IntentFilter f37852a;

        /* renamed from: b, reason: collision with root package name */
        public final BroadcastReceiver f37853b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f37854c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f37855d;

        public c(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
            this.f37852a = intentFilter;
            this.f37853b = broadcastReceiver;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("Receiver{");
            sb2.append(this.f37853b);
            sb2.append(" filter=");
            sb2.append(this.f37852a);
            if (this.f37855d) {
                sb2.append(" DEAD");
            }
            sb2.append("}");
            return sb2.toString();
        }
    }

    public a(Context context) {
        this.f37844a = context;
        this.f37848e = new HandlerC0541a(context.getMainLooper());
    }

    @NonNull
    public static a a(@NonNull Context context) {
        a aVar;
        synchronized (f37842f) {
            if (f37843g == null) {
                f37843g = new a(context.getApplicationContext());
            }
            aVar = f37843g;
        }
        return aVar;
    }

    public final void b(@NonNull BroadcastReceiver broadcastReceiver, @NonNull IntentFilter intentFilter) {
        synchronized (this.f37845b) {
            c cVar = new c(broadcastReceiver, intentFilter);
            ArrayList<c> arrayList = this.f37845b.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                this.f37845b.put(broadcastReceiver, arrayList);
            }
            arrayList.add(cVar);
            for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                String action = intentFilter.getAction(i10);
                ArrayList<c> arrayList2 = this.f37846c.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    this.f37846c.put(action, arrayList2);
                }
                arrayList2.add(cVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(@NonNull Intent intent) {
        Object[] objArr;
        ArrayList<c> arrayList;
        int i10;
        String str;
        boolean z10;
        String str2;
        synchronized (this.f37845b) {
            String action = intent.getAction();
            String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f37844a.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            boolean z11 = true;
            boolean z12 = false;
            if ((intent.getFlags() & 8) != 0) {
                objArr = true;
            } else {
                objArr = false;
            }
            if (objArr != false) {
                Log.v("LocalBroadcastManager", "Resolving type " + resolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
            }
            ArrayList<c> arrayList2 = this.f37846c.get(intent.getAction());
            if (arrayList2 != null) {
                if (objArr != false) {
                    Log.v("LocalBroadcastManager", "Action list: " + arrayList2);
                }
                ArrayList arrayList3 = null;
                int i11 = 0;
                while (i11 < arrayList2.size()) {
                    c cVar = arrayList2.get(i11);
                    if (objArr != false) {
                        Log.v("LocalBroadcastManager", "Matching against filter " + cVar.f37852a);
                    }
                    if (cVar.f37854c) {
                        if (objArr != false) {
                            Log.v("LocalBroadcastManager", "  Filter's target already added");
                        }
                        arrayList = arrayList2;
                        i10 = i11;
                        str = action;
                        z10 = z11;
                    } else {
                        String str3 = action;
                        arrayList = arrayList2;
                        i10 = i11;
                        str = action;
                        z10 = z11;
                        int match = cVar.f37852a.match(str3, resolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                        if (match >= 0) {
                            if (objArr != false) {
                                Log.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(match));
                            }
                            if (arrayList3 == null) {
                                arrayList3 = new ArrayList();
                            }
                            arrayList3.add(cVar);
                            cVar.f37854c = z10;
                        } else if (objArr != false) {
                            if (match != -4) {
                                if (match != -3) {
                                    if (match != -2) {
                                        if (match != -1) {
                                            str2 = "unknown reason";
                                        } else {
                                            str2 = "type";
                                        }
                                    } else {
                                        str2 = "data";
                                    }
                                } else {
                                    str2 = "action";
                                }
                            } else {
                                str2 = "category";
                            }
                            Log.v("LocalBroadcastManager", "  Filter did not match: " + str2);
                        }
                    }
                    i11 = i10 + 1;
                    z11 = z10;
                    arrayList2 = arrayList;
                    action = str;
                    z12 = false;
                }
                boolean z13 = z11;
                if (arrayList3 != null) {
                    for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                        ((c) arrayList3.get(i12)).f37854c = false;
                    }
                    this.f37847d.add(new b(intent, arrayList3));
                    if (!this.f37848e.hasMessages(z13 ? 1 : 0)) {
                        this.f37848e.sendEmptyMessage(z13 ? 1 : 0);
                    }
                    return z13;
                }
            }
            return false;
        }
    }

    public final void d(@NonNull BroadcastReceiver broadcastReceiver) {
        synchronized (this.f37845b) {
            ArrayList<c> remove = this.f37845b.remove(broadcastReceiver);
            if (remove == null) {
                return;
            }
            for (int size = remove.size() - 1; size >= 0; size--) {
                c cVar = remove.get(size);
                cVar.f37855d = true;
                for (int i10 = 0; i10 < cVar.f37852a.countActions(); i10++) {
                    String action = cVar.f37852a.getAction(i10);
                    ArrayList<c> arrayList = this.f37846c.get(action);
                    if (arrayList != null) {
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            c cVar2 = arrayList.get(size2);
                            if (cVar2.f37853b == broadcastReceiver) {
                                cVar2.f37855d = true;
                                arrayList.remove(size2);
                            }
                        }
                        if (arrayList.size() <= 0) {
                            this.f37846c.remove(action);
                        }
                    }
                }
            }
        }
    }
}
