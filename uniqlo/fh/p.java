package fh;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InstallationId.kt */
/* loaded from: classes2.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f13937c = new a();

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f13938a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f13939b;

    /* compiled from: InstallationId.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* compiled from: InstallationId.kt */
        @es.e(c = "com.google.firebase.sessions.InstallationId$Companion", f = "InstallationId.kt", l = {32, 40}, m = "create")
        /* renamed from: fh.p$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0184a extends es.c {

            /* renamed from: a, reason: collision with root package name */
            public Object f13940a;

            /* renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f13941b;

            /* renamed from: d, reason: collision with root package name */
            public int f13943d;

            public C0184a(cs.a<? super C0184a> aVar) {
                super(aVar);
            }

            @Override // es.a
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f13941b = obj;
                this.f13943d |= Integer.MIN_VALUE;
                return a.this.a(null, this);
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(8:5|6|7|(1:(1:(7:11|12|13|14|15|16|17)(2:22|23))(2:24|25))(3:36|37|(1:39))|26|27|28|(1:30)(5:31|14|15|16|17)))|42|6|7|(0)(0)|26|27|28|(0)(0)|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x008e, code lost:
        
            r9 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x008f, code lost:
        
            r7 = r10;
            r10 = r9;
            r9 = r7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0067, code lost:
        
            r10 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0068, code lost:
        
            android.util.Log.w("InstallationId", "Error getting authentication token.", r10);
            r10 = "";
         */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0081 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object a(@NotNull gg.c cVar, @NotNull cs.a<? super p> aVar) {
            C0184a c0184a;
            ds.a aVar2;
            int i10;
            String str;
            Object a10;
            if (aVar instanceof C0184a) {
                c0184a = (C0184a) aVar;
                int i11 = c0184a.f13943d;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c0184a.f13943d = i11 - Integer.MIN_VALUE;
                    Object obj = c0184a.f13941b;
                    aVar2 = ds.a.COROUTINE_SUSPENDED;
                    i10 = c0184a.f13943d;
                    String str2 = "";
                    if (i10 == 0) {
                        if (i10 != 1) {
                            if (i10 == 2) {
                                str = (String) c0184a.f13940a;
                                try {
                                    yr.i.b(obj);
                                    Intrinsics.checkNotNullExpressionValue(obj, "{\n          firebaseInst…ions.id.await()\n        }");
                                    str2 = (String) obj;
                                } catch (Exception e10) {
                                    Exception e11 = e10;
                                    Log.w("InstallationId", "Error getting Firebase installation id .", e11);
                                    return new p(str2, str);
                                }
                                return new p(str2, str);
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        cVar = (gg.c) c0184a.f13940a;
                        yr.i.b(obj);
                    } else {
                        yr.i.b(obj);
                        Task a11 = cVar.a();
                        Intrinsics.checkNotNullExpressionValue(a11, "firebaseInstallations.getToken(false)");
                        c0184a.f13940a = cVar;
                        c0184a.f13943d = 1;
                        obj = gt.c.a(a11, c0184a);
                        if (obj == aVar2) {
                            return aVar2;
                        }
                    }
                    String str3 = ((gg.f) obj).a();
                    Intrinsics.checkNotNullExpressionValue(str3, "{\n          firebaseInst…).await().token\n        }");
                    Task<String> id2 = cVar.getId();
                    Intrinsics.checkNotNullExpressionValue(id2, "firebaseInstallations.id");
                    c0184a.f13940a = str3;
                    c0184a.f13943d = 2;
                    a10 = gt.c.a(id2, c0184a);
                    if (a10 != aVar2) {
                        return aVar2;
                    }
                    String str4 = str3;
                    obj = a10;
                    str = str4;
                    Intrinsics.checkNotNullExpressionValue(obj, "{\n          firebaseInst…ions.id.await()\n        }");
                    str2 = (String) obj;
                    return new p(str2, str);
                }
            }
            c0184a = new C0184a(aVar);
            Object obj2 = c0184a.f13941b;
            aVar2 = ds.a.COROUTINE_SUSPENDED;
            i10 = c0184a.f13943d;
            String str22 = "";
            if (i10 == 0) {
            }
            String str32 = ((gg.f) obj2).a();
            Intrinsics.checkNotNullExpressionValue(str32, "{\n          firebaseInst…).await().token\n        }");
            Task<String> id22 = cVar.getId();
            Intrinsics.checkNotNullExpressionValue(id22, "firebaseInstallations.id");
            c0184a.f13940a = str32;
            c0184a.f13943d = 2;
            a10 = gt.c.a(id22, c0184a);
            if (a10 != aVar2) {
            }
        }
    }

    public p(String str, String str2) {
        this.f13938a = str;
        this.f13939b = str2;
    }
}
