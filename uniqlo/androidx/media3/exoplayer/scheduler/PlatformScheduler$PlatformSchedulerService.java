package androidx.media3.exoplayer.scheduler;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.PersistableBundle;
import android.os.PowerManager;
import d2.k;
import d2.y;

/* loaded from: classes.dex */
public final class PlatformScheduler$PlatformSchedulerService extends JobService {
    /* JADX WARN: Code restructure failed: missing block: B:84:0x004e, code lost:
    
        if (r7.hasCapability(16) != false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0072  */
    @Override // android.app.job.JobService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onStartJob(JobParameters jobParameters) {
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        int intExtra;
        boolean z17;
        boolean z18;
        PersistableBundle extras = jobParameters.getExtras();
        int i11 = extras.getInt("requirements");
        if ((i11 & 2) != 0) {
            i11 |= 1;
        }
        if ((i11 & 1) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Object systemService = getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (y.f11361a >= 24) {
                    Network activeNetwork = connectivityManager.getActiveNetwork();
                    if (activeNetwork != null) {
                        try {
                            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                            if (networkCapabilities != null) {
                            }
                        } catch (SecurityException unused) {
                        }
                    }
                    z17 = false;
                    if (z17) {
                        if ((i11 & 2) != 0) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (z18 && connectivityManager.isActiveNetworkMetered()) {
                            i10 = 2;
                            if ((i11 & 8) != 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                Intent registerReceiver = registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                if (registerReceiver == null || ((intExtra = registerReceiver.getIntExtra("status", -1)) != 2 && intExtra != 5)) {
                                    z16 = false;
                                } else {
                                    z16 = true;
                                }
                                if (!z16) {
                                    i10 |= 8;
                                }
                            }
                            if ((i11 & 4) != 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                Object systemService2 = getSystemService("power");
                                systemService2.getClass();
                                PowerManager powerManager = (PowerManager) systemService2;
                                int i12 = y.f11361a;
                                if (i12 >= 23) {
                                    z15 = powerManager.isDeviceIdleMode();
                                } else if (i12 < 20 ? !powerManager.isScreenOn() : !powerManager.isInteractive()) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                if (!z15) {
                                    i10 |= 4;
                                }
                            }
                            if ((i11 & 16) != 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                if (registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (!z14) {
                                    i10 |= 16;
                                }
                            }
                            if (i10 == 0) {
                                String string = extras.getString("service_action");
                                string.getClass();
                                String string2 = extras.getString("service_package");
                                string2.getClass();
                                Intent intent = new Intent(string).setPackage(string2);
                                if (y.f11361a >= 26) {
                                    startForegroundService(intent);
                                } else {
                                    startService(intent);
                                }
                            } else {
                                k.f("PlatformScheduler", "Requirements not met: " + i10);
                                jobFinished(jobParameters, true);
                            }
                            return false;
                        }
                    }
                }
                z17 = true;
                if (z17) {
                }
            }
            i10 = i11 & 3;
            if ((i11 & 8) != 0) {
            }
            if (z11) {
            }
            if ((i11 & 4) != 0) {
            }
            if (z12) {
            }
            if ((i11 & 16) != 0) {
            }
            if (z13) {
            }
            if (i10 == 0) {
            }
            return false;
        }
        i10 = 0;
        if ((i11 & 8) != 0) {
        }
        if (z11) {
        }
        if ((i11 & 4) != 0) {
        }
        if (z12) {
        }
        if ((i11 & 16) != 0) {
        }
        if (z13) {
        }
        if (i10 == 0) {
        }
        return false;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}
