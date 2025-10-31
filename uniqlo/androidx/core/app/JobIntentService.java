package androidx.core.app;

import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.IBinder;
import androidx.annotation.NonNull;
import java.util.HashMap;

@Deprecated
/* loaded from: classes.dex */
public abstract class JobIntentService extends Service {

    /* renamed from: a, reason: collision with root package name */
    public b f3008a;

    /* renamed from: b, reason: collision with root package name */
    public a f3009b;

    /* loaded from: classes.dex */
    public final class a extends AsyncTask<Void, Void, Void> {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x004f A[SYNTHETIC] */
        @Override // android.os.AsyncTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Void doInBackground(Void[] voidArr) {
            b.a aVar;
            while (true) {
                b bVar = JobIntentService.this.f3008a;
                bVar.getClass();
                synchronized (bVar.f3012b) {
                    JobParameters jobParameters = bVar.f3013c;
                    if (jobParameters != null) {
                        JobWorkItem dequeueWork = jobParameters.dequeueWork();
                        if (dequeueWork != null) {
                            dequeueWork.getIntent().setExtrasClassLoader(bVar.f3011a.getClassLoader());
                            aVar = new b.a(dequeueWork);
                            if (aVar != null) {
                                return null;
                            }
                            JobIntentService jobIntentService = JobIntentService.this;
                            aVar.f3014a.getIntent();
                            jobIntentService.a();
                            synchronized (b.this.f3012b) {
                                JobParameters jobParameters2 = b.this.f3013c;
                                if (jobParameters2 != null) {
                                    jobParameters2.completeWork(aVar.f3014a);
                                }
                            }
                        }
                    }
                }
                aVar = null;
                if (aVar != null) {
                }
            }
        }

        @Override // android.os.AsyncTask
        public final void onCancelled(Void r1) {
            JobIntentService.this.getClass();
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Void r1) {
            JobIntentService.this.getClass();
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends JobServiceEngine {

        /* renamed from: a, reason: collision with root package name */
        public final JobIntentService f3011a;

        /* renamed from: b, reason: collision with root package name */
        public final Object f3012b;

        /* renamed from: c, reason: collision with root package name */
        public JobParameters f3013c;

        /* loaded from: classes.dex */
        public final class a {

            /* renamed from: a, reason: collision with root package name */
            public final JobWorkItem f3014a;

            public a(JobWorkItem jobWorkItem) {
                this.f3014a = jobWorkItem;
            }
        }

        public b(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f3012b = new Object();
            this.f3011a = jobIntentService;
        }

        @Override // android.app.job.JobServiceEngine
        public final boolean onStartJob(JobParameters jobParameters) {
            this.f3013c = jobParameters;
            JobIntentService jobIntentService = this.f3011a;
            if (jobIntentService.f3009b == null) {
                a aVar = new a();
                jobIntentService.f3009b = aVar;
                aVar.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
                return true;
            }
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public final boolean onStopJob(JobParameters jobParameters) {
            a aVar = this.f3011a.f3009b;
            if (aVar != null) {
                aVar.cancel(false);
            }
            synchronized (this.f3012b) {
                this.f3013c = null;
            }
            return true;
        }
    }

    static {
        new HashMap();
    }

    public abstract void a();

    @Override // android.app.Service
    public final IBinder onBind(@NonNull Intent intent) {
        b bVar = this.f3008a;
        if (bVar != null) {
            return bVar.getBinder();
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f3008a = new b(this);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        return 2;
    }
}
