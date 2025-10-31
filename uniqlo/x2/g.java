package x2;

import android.content.Context;
import android.os.Handler;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.facebook.stetho.server.http.HttpStatus;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import d2.o;
import d2.s;
import d2.y;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import x2.d;
import xd.n0;
import xd.t;
import xd.u;

/* compiled from: DefaultBandwidthMeter.java */
/* loaded from: classes.dex */
public final class g implements d, e2.i {

    /* renamed from: n, reason: collision with root package name */
    public static final n0 f35082n = t.v(4400000L, 3200000L, 2300000L, 1600000L, 810000L);

    /* renamed from: o, reason: collision with root package name */
    public static final n0 f35083o = t.v(1400000L, 990000L, 730000L, 510000L, 230000L);

    /* renamed from: p, reason: collision with root package name */
    public static final n0 f35084p = t.v(2100000L, 1400000L, 1000000L, 890000L, 640000L);

    /* renamed from: q, reason: collision with root package name */
    public static final n0 f35085q = t.v(2600000L, 1700000L, 1300000L, 1000000L, 700000L);

    /* renamed from: r, reason: collision with root package name */
    public static final n0 f35086r = t.v(5700000L, 3700000L, 2300000L, 1700000L, 990000L);

    /* renamed from: s, reason: collision with root package name */
    public static final n0 f35087s = t.v(2800000L, 1800000L, 1400000L, 1100000L, 870000L);

    /* renamed from: t, reason: collision with root package name */
    public static g f35088t;

    /* renamed from: a, reason: collision with root package name */
    public final u<Integer, Long> f35089a;

    /* renamed from: b, reason: collision with root package name */
    public final d.a.C0507a f35090b = new d.a.C0507a();

    /* renamed from: c, reason: collision with root package name */
    public final i f35091c;

    /* renamed from: d, reason: collision with root package name */
    public final d2.b f35092d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f35093e;

    /* renamed from: f, reason: collision with root package name */
    public int f35094f;

    /* renamed from: g, reason: collision with root package name */
    public long f35095g;
    public long h;

    /* renamed from: i, reason: collision with root package name */
    public int f35096i;

    /* renamed from: j, reason: collision with root package name */
    public long f35097j;

    /* renamed from: k, reason: collision with root package name */
    public long f35098k;

    /* renamed from: l, reason: collision with root package name */
    public long f35099l;

    /* renamed from: m, reason: collision with root package name */
    public long f35100m;

    /* compiled from: DefaultBandwidthMeter.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Context f35101a;

        /* renamed from: b, reason: collision with root package name */
        public final HashMap f35102b;

        /* renamed from: c, reason: collision with root package name */
        public final int f35103c;

        /* renamed from: d, reason: collision with root package name */
        public final s f35104d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f35105e;

        /* JADX WARN: Removed duplicated region for block: B:100:0x01e9  */
        /* JADX WARN: Removed duplicated region for block: B:103:0x01f7  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0205  */
        /* JADX WARN: Removed duplicated region for block: B:109:0x0213  */
        /* JADX WARN: Removed duplicated region for block: B:112:0x0221  */
        /* JADX WARN: Removed duplicated region for block: B:115:0x022f  */
        /* JADX WARN: Removed duplicated region for block: B:118:0x023d  */
        /* JADX WARN: Removed duplicated region for block: B:121:0x024b  */
        /* JADX WARN: Removed duplicated region for block: B:124:0x0259  */
        /* JADX WARN: Removed duplicated region for block: B:127:0x0267  */
        /* JADX WARN: Removed duplicated region for block: B:130:0x0275  */
        /* JADX WARN: Removed duplicated region for block: B:133:0x0283  */
        /* JADX WARN: Removed duplicated region for block: B:136:0x0291  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x029f  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:142:0x02ad  */
        /* JADX WARN: Removed duplicated region for block: B:145:0x02bb  */
        /* JADX WARN: Removed duplicated region for block: B:148:0x02c9  */
        /* JADX WARN: Removed duplicated region for block: B:151:0x02d7  */
        /* JADX WARN: Removed duplicated region for block: B:154:0x02e5  */
        /* JADX WARN: Removed duplicated region for block: B:157:0x02f3  */
        /* JADX WARN: Removed duplicated region for block: B:160:0x0301  */
        /* JADX WARN: Removed duplicated region for block: B:163:0x030f  */
        /* JADX WARN: Removed duplicated region for block: B:166:0x031d  */
        /* JADX WARN: Removed duplicated region for block: B:169:0x032b  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:172:0x0339  */
        /* JADX WARN: Removed duplicated region for block: B:175:0x0347  */
        /* JADX WARN: Removed duplicated region for block: B:178:0x0355  */
        /* JADX WARN: Removed duplicated region for block: B:181:0x0363  */
        /* JADX WARN: Removed duplicated region for block: B:184:0x0371  */
        /* JADX WARN: Removed duplicated region for block: B:187:0x037f  */
        /* JADX WARN: Removed duplicated region for block: B:190:0x038d  */
        /* JADX WARN: Removed duplicated region for block: B:193:0x039b  */
        /* JADX WARN: Removed duplicated region for block: B:196:0x03a9  */
        /* JADX WARN: Removed duplicated region for block: B:199:0x03b7  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:202:0x03c5  */
        /* JADX WARN: Removed duplicated region for block: B:205:0x03d3  */
        /* JADX WARN: Removed duplicated region for block: B:208:0x03e1  */
        /* JADX WARN: Removed duplicated region for block: B:211:0x03ef  */
        /* JADX WARN: Removed duplicated region for block: B:214:0x03fd  */
        /* JADX WARN: Removed duplicated region for block: B:217:0x040b  */
        /* JADX WARN: Removed duplicated region for block: B:220:0x0419  */
        /* JADX WARN: Removed duplicated region for block: B:223:0x0427  */
        /* JADX WARN: Removed duplicated region for block: B:226:0x0435  */
        /* JADX WARN: Removed duplicated region for block: B:229:0x0443  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:232:0x0451  */
        /* JADX WARN: Removed duplicated region for block: B:235:0x045f  */
        /* JADX WARN: Removed duplicated region for block: B:238:0x046d  */
        /* JADX WARN: Removed duplicated region for block: B:241:0x047b  */
        /* JADX WARN: Removed duplicated region for block: B:244:0x0489  */
        /* JADX WARN: Removed duplicated region for block: B:247:0x0497  */
        /* JADX WARN: Removed duplicated region for block: B:250:0x04a5  */
        /* JADX WARN: Removed duplicated region for block: B:253:0x04b3  */
        /* JADX WARN: Removed duplicated region for block: B:256:0x04c1  */
        /* JADX WARN: Removed duplicated region for block: B:259:0x04cf  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:262:0x04dd  */
        /* JADX WARN: Removed duplicated region for block: B:265:0x04eb  */
        /* JADX WARN: Removed duplicated region for block: B:268:0x04f9  */
        /* JADX WARN: Removed duplicated region for block: B:271:0x0507  */
        /* JADX WARN: Removed duplicated region for block: B:274:0x0515  */
        /* JADX WARN: Removed duplicated region for block: B:277:0x0523  */
        /* JADX WARN: Removed duplicated region for block: B:280:0x0531  */
        /* JADX WARN: Removed duplicated region for block: B:283:0x053f  */
        /* JADX WARN: Removed duplicated region for block: B:286:0x054d  */
        /* JADX WARN: Removed duplicated region for block: B:289:0x055b  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
        /* JADX WARN: Removed duplicated region for block: B:292:0x0569  */
        /* JADX WARN: Removed duplicated region for block: B:295:0x0577  */
        /* JADX WARN: Removed duplicated region for block: B:298:0x0585  */
        /* JADX WARN: Removed duplicated region for block: B:301:0x0593  */
        /* JADX WARN: Removed duplicated region for block: B:304:0x05a1  */
        /* JADX WARN: Removed duplicated region for block: B:307:0x05af  */
        /* JADX WARN: Removed duplicated region for block: B:310:0x05bd  */
        /* JADX WARN: Removed duplicated region for block: B:313:0x05cb  */
        /* JADX WARN: Removed duplicated region for block: B:316:0x05d9  */
        /* JADX WARN: Removed duplicated region for block: B:319:0x05e7  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
        /* JADX WARN: Removed duplicated region for block: B:322:0x05f5  */
        /* JADX WARN: Removed duplicated region for block: B:325:0x0603  */
        /* JADX WARN: Removed duplicated region for block: B:328:0x0611  */
        /* JADX WARN: Removed duplicated region for block: B:331:0x061f  */
        /* JADX WARN: Removed duplicated region for block: B:334:0x062d  */
        /* JADX WARN: Removed duplicated region for block: B:337:0x063b  */
        /* JADX WARN: Removed duplicated region for block: B:340:0x0649  */
        /* JADX WARN: Removed duplicated region for block: B:343:0x0657  */
        /* JADX WARN: Removed duplicated region for block: B:346:0x0665  */
        /* JADX WARN: Removed duplicated region for block: B:349:0x0673  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
        /* JADX WARN: Removed duplicated region for block: B:352:0x0681  */
        /* JADX WARN: Removed duplicated region for block: B:355:0x068f  */
        /* JADX WARN: Removed duplicated region for block: B:358:0x069d  */
        /* JADX WARN: Removed duplicated region for block: B:361:0x06ab  */
        /* JADX WARN: Removed duplicated region for block: B:364:0x06b9  */
        /* JADX WARN: Removed duplicated region for block: B:367:0x06c7  */
        /* JADX WARN: Removed duplicated region for block: B:370:0x06d5  */
        /* JADX WARN: Removed duplicated region for block: B:373:0x06e3  */
        /* JADX WARN: Removed duplicated region for block: B:376:0x06f1  */
        /* JADX WARN: Removed duplicated region for block: B:379:0x06ff  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00c3  */
        /* JADX WARN: Removed duplicated region for block: B:382:0x070d  */
        /* JADX WARN: Removed duplicated region for block: B:385:0x071b  */
        /* JADX WARN: Removed duplicated region for block: B:388:0x0729  */
        /* JADX WARN: Removed duplicated region for block: B:391:0x0737  */
        /* JADX WARN: Removed duplicated region for block: B:394:0x0745  */
        /* JADX WARN: Removed duplicated region for block: B:397:0x0753  */
        /* JADX WARN: Removed duplicated region for block: B:400:0x0761  */
        /* JADX WARN: Removed duplicated region for block: B:403:0x076f  */
        /* JADX WARN: Removed duplicated region for block: B:406:0x077d  */
        /* JADX WARN: Removed duplicated region for block: B:409:0x078b  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00d1  */
        /* JADX WARN: Removed duplicated region for block: B:412:0x0799  */
        /* JADX WARN: Removed duplicated region for block: B:415:0x07a7  */
        /* JADX WARN: Removed duplicated region for block: B:418:0x07b5  */
        /* JADX WARN: Removed duplicated region for block: B:421:0x07c3  */
        /* JADX WARN: Removed duplicated region for block: B:424:0x07d1  */
        /* JADX WARN: Removed duplicated region for block: B:427:0x07df  */
        /* JADX WARN: Removed duplicated region for block: B:430:0x07ed  */
        /* JADX WARN: Removed duplicated region for block: B:433:0x07fb  */
        /* JADX WARN: Removed duplicated region for block: B:436:0x0809  */
        /* JADX WARN: Removed duplicated region for block: B:439:0x0817  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
        /* JADX WARN: Removed duplicated region for block: B:442:0x0825  */
        /* JADX WARN: Removed duplicated region for block: B:445:0x0833  */
        /* JADX WARN: Removed duplicated region for block: B:448:0x0841  */
        /* JADX WARN: Removed duplicated region for block: B:451:0x084f  */
        /* JADX WARN: Removed duplicated region for block: B:454:0x085d  */
        /* JADX WARN: Removed duplicated region for block: B:457:0x086b  */
        /* JADX WARN: Removed duplicated region for block: B:460:0x0879  */
        /* JADX WARN: Removed duplicated region for block: B:463:0x0887  */
        /* JADX WARN: Removed duplicated region for block: B:466:0x0895  */
        /* JADX WARN: Removed duplicated region for block: B:469:0x08a3  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
        /* JADX WARN: Removed duplicated region for block: B:472:0x08b1  */
        /* JADX WARN: Removed duplicated region for block: B:475:0x08bf  */
        /* JADX WARN: Removed duplicated region for block: B:478:0x08cd  */
        /* JADX WARN: Removed duplicated region for block: B:481:0x08db  */
        /* JADX WARN: Removed duplicated region for block: B:484:0x08e9  */
        /* JADX WARN: Removed duplicated region for block: B:487:0x08f7  */
        /* JADX WARN: Removed duplicated region for block: B:490:0x0905  */
        /* JADX WARN: Removed duplicated region for block: B:493:0x0913  */
        /* JADX WARN: Removed duplicated region for block: B:496:0x0921  */
        /* JADX WARN: Removed duplicated region for block: B:499:0x092f  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00fb  */
        /* JADX WARN: Removed duplicated region for block: B:502:0x093d  */
        /* JADX WARN: Removed duplicated region for block: B:505:0x094b  */
        /* JADX WARN: Removed duplicated region for block: B:508:0x0959  */
        /* JADX WARN: Removed duplicated region for block: B:511:0x0967  */
        /* JADX WARN: Removed duplicated region for block: B:514:0x0975  */
        /* JADX WARN: Removed duplicated region for block: B:517:0x0983  */
        /* JADX WARN: Removed duplicated region for block: B:520:0x0991  */
        /* JADX WARN: Removed duplicated region for block: B:523:0x099f  */
        /* JADX WARN: Removed duplicated region for block: B:526:0x09ad  */
        /* JADX WARN: Removed duplicated region for block: B:529:0x09bb  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0109  */
        /* JADX WARN: Removed duplicated region for block: B:532:0x09c9  */
        /* JADX WARN: Removed duplicated region for block: B:535:0x09d7  */
        /* JADX WARN: Removed duplicated region for block: B:538:0x09e5  */
        /* JADX WARN: Removed duplicated region for block: B:541:0x09f3  */
        /* JADX WARN: Removed duplicated region for block: B:544:0x0a01  */
        /* JADX WARN: Removed duplicated region for block: B:547:0x0a0f  */
        /* JADX WARN: Removed duplicated region for block: B:550:0x0a1d  */
        /* JADX WARN: Removed duplicated region for block: B:553:0x0a2b  */
        /* JADX WARN: Removed duplicated region for block: B:556:0x0a39  */
        /* JADX WARN: Removed duplicated region for block: B:559:0x0a47  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0117  */
        /* JADX WARN: Removed duplicated region for block: B:562:0x0a55  */
        /* JADX WARN: Removed duplicated region for block: B:565:0x0a63  */
        /* JADX WARN: Removed duplicated region for block: B:568:0x0a71  */
        /* JADX WARN: Removed duplicated region for block: B:571:0x0a7f  */
        /* JADX WARN: Removed duplicated region for block: B:574:0x0a8d  */
        /* JADX WARN: Removed duplicated region for block: B:577:0x0a9b  */
        /* JADX WARN: Removed duplicated region for block: B:580:0x0aa9  */
        /* JADX WARN: Removed duplicated region for block: B:583:0x0ab7  */
        /* JADX WARN: Removed duplicated region for block: B:586:0x0ac5  */
        /* JADX WARN: Removed duplicated region for block: B:589:0x0ad3  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0125  */
        /* JADX WARN: Removed duplicated region for block: B:592:0x0ae1  */
        /* JADX WARN: Removed duplicated region for block: B:595:0x0aef  */
        /* JADX WARN: Removed duplicated region for block: B:598:0x0afd  */
        /* JADX WARN: Removed duplicated region for block: B:601:0x0b0b  */
        /* JADX WARN: Removed duplicated region for block: B:604:0x0b19  */
        /* JADX WARN: Removed duplicated region for block: B:607:0x0b27  */
        /* JADX WARN: Removed duplicated region for block: B:610:0x0b35  */
        /* JADX WARN: Removed duplicated region for block: B:613:0x0b43  */
        /* JADX WARN: Removed duplicated region for block: B:616:0x0b51  */
        /* JADX WARN: Removed duplicated region for block: B:619:0x0b5f  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0133  */
        /* JADX WARN: Removed duplicated region for block: B:622:0x0b6d  */
        /* JADX WARN: Removed duplicated region for block: B:625:0x0b7b  */
        /* JADX WARN: Removed duplicated region for block: B:628:0x0b89  */
        /* JADX WARN: Removed duplicated region for block: B:631:0x0b97  */
        /* JADX WARN: Removed duplicated region for block: B:634:0x0ba5  */
        /* JADX WARN: Removed duplicated region for block: B:637:0x0bb3  */
        /* JADX WARN: Removed duplicated region for block: B:640:0x0bc1  */
        /* JADX WARN: Removed duplicated region for block: B:643:0x0bcf  */
        /* JADX WARN: Removed duplicated region for block: B:646:0x0bdd  */
        /* JADX WARN: Removed duplicated region for block: B:649:0x0beb  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0141  */
        /* JADX WARN: Removed duplicated region for block: B:652:0x0bf9  */
        /* JADX WARN: Removed duplicated region for block: B:655:0x0c07  */
        /* JADX WARN: Removed duplicated region for block: B:658:0x0c15  */
        /* JADX WARN: Removed duplicated region for block: B:661:0x0c23  */
        /* JADX WARN: Removed duplicated region for block: B:664:0x0c31  */
        /* JADX WARN: Removed duplicated region for block: B:667:0x0c3f  */
        /* JADX WARN: Removed duplicated region for block: B:670:0x0c4d  */
        /* JADX WARN: Removed duplicated region for block: B:673:0x0c5b  */
        /* JADX WARN: Removed duplicated region for block: B:676:0x0c69  */
        /* JADX WARN: Removed duplicated region for block: B:679:0x0c77  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x014f  */
        /* JADX WARN: Removed duplicated region for block: B:682:0x0c85  */
        /* JADX WARN: Removed duplicated region for block: B:685:0x0c93  */
        /* JADX WARN: Removed duplicated region for block: B:688:0x0ca1  */
        /* JADX WARN: Removed duplicated region for block: B:691:0x0caf  */
        /* JADX WARN: Removed duplicated region for block: B:694:0x0cbd  */
        /* JADX WARN: Removed duplicated region for block: B:697:0x0cca  */
        /* JADX WARN: Removed duplicated region for block: B:700:0x0cd7  */
        /* JADX WARN: Removed duplicated region for block: B:703:0x0ce4  */
        /* JADX WARN: Removed duplicated region for block: B:706:0x0cf0  */
        /* JADX WARN: Removed duplicated region for block: B:709:0x0cfb  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x015d  */
        /* JADX WARN: Removed duplicated region for block: B:712:0x0d06  */
        /* JADX WARN: Removed duplicated region for block: B:715:0x0d11  */
        /* JADX WARN: Removed duplicated region for block: B:718:0x0d1c  */
        /* JADX WARN: Removed duplicated region for block: B:721:0x0d27  */
        /* JADX WARN: Removed duplicated region for block: B:724:0x0d32  */
        /* JADX WARN: Removed duplicated region for block: B:728:0x0d3f  */
        /* JADX WARN: Removed duplicated region for block: B:732:0x0d46  */
        /* JADX WARN: Removed duplicated region for block: B:733:0x0d4d  */
        /* JADX WARN: Removed duplicated region for block: B:734:0x0d54  */
        /* JADX WARN: Removed duplicated region for block: B:735:0x0d5b  */
        /* JADX WARN: Removed duplicated region for block: B:736:0x0d62  */
        /* JADX WARN: Removed duplicated region for block: B:737:0x0d69  */
        /* JADX WARN: Removed duplicated region for block: B:738:0x0d70  */
        /* JADX WARN: Removed duplicated region for block: B:739:0x0d77  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x016b  */
        /* JADX WARN: Removed duplicated region for block: B:740:0x0d7e  */
        /* JADX WARN: Removed duplicated region for block: B:741:0x0d85  */
        /* JADX WARN: Removed duplicated region for block: B:742:0x0d8c  */
        /* JADX WARN: Removed duplicated region for block: B:743:0x0d93  */
        /* JADX WARN: Removed duplicated region for block: B:744:0x0d9a  */
        /* JADX WARN: Removed duplicated region for block: B:745:0x0da1  */
        /* JADX WARN: Removed duplicated region for block: B:746:0x0da8  */
        /* JADX WARN: Removed duplicated region for block: B:747:0x0daf  */
        /* JADX WARN: Removed duplicated region for block: B:748:0x0db6  */
        /* JADX WARN: Removed duplicated region for block: B:749:0x0dbd  */
        /* JADX WARN: Removed duplicated region for block: B:750:0x0dc4  */
        /* JADX WARN: Removed duplicated region for block: B:751:0x0dcb  */
        /* JADX WARN: Removed duplicated region for block: B:752:0x0dd2  */
        /* JADX WARN: Removed duplicated region for block: B:753:0x0dd9  */
        /* JADX WARN: Removed duplicated region for block: B:754:0x0de0  */
        /* JADX WARN: Removed duplicated region for block: B:755:0x0de7  */
        /* JADX WARN: Removed duplicated region for block: B:756:0x0dee  */
        /* JADX WARN: Removed duplicated region for block: B:757:0x0df5  */
        /* JADX WARN: Removed duplicated region for block: B:758:0x0dfc  */
        /* JADX WARN: Removed duplicated region for block: B:759:0x0e03  */
        /* JADX WARN: Removed duplicated region for block: B:760:0x0e0a  */
        /* JADX WARN: Removed duplicated region for block: B:761:0x0e11  */
        /* JADX WARN: Removed duplicated region for block: B:762:0x0e18  */
        /* JADX WARN: Removed duplicated region for block: B:763:0x0e1f  */
        /* JADX WARN: Removed duplicated region for block: B:764:0x0e26  */
        /* JADX WARN: Removed duplicated region for block: B:765:0x0e2d  */
        /* JADX WARN: Removed duplicated region for block: B:766:0x0e34  */
        /* JADX WARN: Removed duplicated region for block: B:767:0x0e3b  */
        /* JADX WARN: Removed duplicated region for block: B:768:0x0e42  */
        /* JADX WARN: Removed duplicated region for block: B:769:0x0e49  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0179  */
        /* JADX WARN: Removed duplicated region for block: B:770:0x0e50  */
        /* JADX WARN: Removed duplicated region for block: B:771:0x0e57  */
        /* JADX WARN: Removed duplicated region for block: B:772:0x0e5e  */
        /* JADX WARN: Removed duplicated region for block: B:773:0x0e65  */
        /* JADX WARN: Removed duplicated region for block: B:774:0x0e6c  */
        /* JADX WARN: Removed duplicated region for block: B:775:0x0e73  */
        /* JADX WARN: Removed duplicated region for block: B:776:0x0e7a  */
        /* JADX WARN: Removed duplicated region for block: B:777:0x0e81  */
        /* JADX WARN: Removed duplicated region for block: B:778:0x0e88  */
        /* JADX WARN: Removed duplicated region for block: B:779:0x0e8f  */
        /* JADX WARN: Removed duplicated region for block: B:780:0x0e96  */
        /* JADX WARN: Removed duplicated region for block: B:781:0x0e9d  */
        /* JADX WARN: Removed duplicated region for block: B:782:0x0ea4  */
        /* JADX WARN: Removed duplicated region for block: B:783:0x0eab  */
        /* JADX WARN: Removed duplicated region for block: B:784:0x0eb2  */
        /* JADX WARN: Removed duplicated region for block: B:785:0x0eb9  */
        /* JADX WARN: Removed duplicated region for block: B:786:0x0ec0  */
        /* JADX WARN: Removed duplicated region for block: B:787:0x0ec7  */
        /* JADX WARN: Removed duplicated region for block: B:788:0x0ece  */
        /* JADX WARN: Removed duplicated region for block: B:789:0x0ed5  */
        /* JADX WARN: Removed duplicated region for block: B:790:0x0edc  */
        /* JADX WARN: Removed duplicated region for block: B:791:0x0ee3  */
        /* JADX WARN: Removed duplicated region for block: B:792:0x0eea  */
        /* JADX WARN: Removed duplicated region for block: B:793:0x0ef1  */
        /* JADX WARN: Removed duplicated region for block: B:794:0x0ef8  */
        /* JADX WARN: Removed duplicated region for block: B:795:0x0eff  */
        /* JADX WARN: Removed duplicated region for block: B:796:0x0f06  */
        /* JADX WARN: Removed duplicated region for block: B:797:0x0f0d  */
        /* JADX WARN: Removed duplicated region for block: B:798:0x0f14  */
        /* JADX WARN: Removed duplicated region for block: B:799:0x0f1b  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x0187  */
        /* JADX WARN: Removed duplicated region for block: B:800:0x0f22  */
        /* JADX WARN: Removed duplicated region for block: B:801:0x0f29  */
        /* JADX WARN: Removed duplicated region for block: B:802:0x0f30  */
        /* JADX WARN: Removed duplicated region for block: B:803:0x0f37  */
        /* JADX WARN: Removed duplicated region for block: B:804:0x0f3e  */
        /* JADX WARN: Removed duplicated region for block: B:805:0x0f45  */
        /* JADX WARN: Removed duplicated region for block: B:806:0x0f4c  */
        /* JADX WARN: Removed duplicated region for block: B:807:0x0f53  */
        /* JADX WARN: Removed duplicated region for block: B:808:0x0f5a  */
        /* JADX WARN: Removed duplicated region for block: B:809:0x0f61  */
        /* JADX WARN: Removed duplicated region for block: B:810:0x0f68  */
        /* JADX WARN: Removed duplicated region for block: B:811:0x0f6f  */
        /* JADX WARN: Removed duplicated region for block: B:812:0x0f76  */
        /* JADX WARN: Removed duplicated region for block: B:813:0x0f7d  */
        /* JADX WARN: Removed duplicated region for block: B:814:0x0f84  */
        /* JADX WARN: Removed duplicated region for block: B:815:0x0f8b  */
        /* JADX WARN: Removed duplicated region for block: B:816:0x0f92  */
        /* JADX WARN: Removed duplicated region for block: B:817:0x0f99  */
        /* JADX WARN: Removed duplicated region for block: B:818:0x0fa0  */
        /* JADX WARN: Removed duplicated region for block: B:819:0x0fa7  */
        /* JADX WARN: Removed duplicated region for block: B:820:0x0fae  */
        /* JADX WARN: Removed duplicated region for block: B:821:0x0fb5  */
        /* JADX WARN: Removed duplicated region for block: B:822:0x0fbc  */
        /* JADX WARN: Removed duplicated region for block: B:823:0x0fc3  */
        /* JADX WARN: Removed duplicated region for block: B:824:0x0fca  */
        /* JADX WARN: Removed duplicated region for block: B:825:0x0fd1  */
        /* JADX WARN: Removed duplicated region for block: B:826:0x0fd8  */
        /* JADX WARN: Removed duplicated region for block: B:827:0x0fdf  */
        /* JADX WARN: Removed duplicated region for block: B:828:0x0fe6  */
        /* JADX WARN: Removed duplicated region for block: B:829:0x0fed  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x0195  */
        /* JADX WARN: Removed duplicated region for block: B:830:0x0ff4  */
        /* JADX WARN: Removed duplicated region for block: B:831:0x0ffb  */
        /* JADX WARN: Removed duplicated region for block: B:832:0x1002  */
        /* JADX WARN: Removed duplicated region for block: B:833:0x1009  */
        /* JADX WARN: Removed duplicated region for block: B:834:0x1010  */
        /* JADX WARN: Removed duplicated region for block: B:835:0x1017  */
        /* JADX WARN: Removed duplicated region for block: B:836:0x101e  */
        /* JADX WARN: Removed duplicated region for block: B:837:0x1025  */
        /* JADX WARN: Removed duplicated region for block: B:838:0x102c  */
        /* JADX WARN: Removed duplicated region for block: B:839:0x1033  */
        /* JADX WARN: Removed duplicated region for block: B:840:0x103a  */
        /* JADX WARN: Removed duplicated region for block: B:841:0x1041  */
        /* JADX WARN: Removed duplicated region for block: B:842:0x1048  */
        /* JADX WARN: Removed duplicated region for block: B:843:0x104f  */
        /* JADX WARN: Removed duplicated region for block: B:844:0x1056  */
        /* JADX WARN: Removed duplicated region for block: B:845:0x105d  */
        /* JADX WARN: Removed duplicated region for block: B:846:0x1064  */
        /* JADX WARN: Removed duplicated region for block: B:847:0x106b  */
        /* JADX WARN: Removed duplicated region for block: B:848:0x1072  */
        /* JADX WARN: Removed duplicated region for block: B:849:0x1079  */
        /* JADX WARN: Removed duplicated region for block: B:850:0x1080  */
        /* JADX WARN: Removed duplicated region for block: B:851:0x1087  */
        /* JADX WARN: Removed duplicated region for block: B:852:0x108e  */
        /* JADX WARN: Removed duplicated region for block: B:853:0x1095  */
        /* JADX WARN: Removed duplicated region for block: B:854:0x109c  */
        /* JADX WARN: Removed duplicated region for block: B:855:0x10a3  */
        /* JADX WARN: Removed duplicated region for block: B:856:0x10aa  */
        /* JADX WARN: Removed duplicated region for block: B:857:0x10b1  */
        /* JADX WARN: Removed duplicated region for block: B:858:0x10b8  */
        /* JADX WARN: Removed duplicated region for block: B:859:0x10bf  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x01a3  */
        /* JADX WARN: Removed duplicated region for block: B:860:0x10c6  */
        /* JADX WARN: Removed duplicated region for block: B:861:0x10cd  */
        /* JADX WARN: Removed duplicated region for block: B:862:0x10d4  */
        /* JADX WARN: Removed duplicated region for block: B:863:0x10db  */
        /* JADX WARN: Removed duplicated region for block: B:864:0x10e2  */
        /* JADX WARN: Removed duplicated region for block: B:865:0x10e9  */
        /* JADX WARN: Removed duplicated region for block: B:866:0x10f0  */
        /* JADX WARN: Removed duplicated region for block: B:867:0x10f7  */
        /* JADX WARN: Removed duplicated region for block: B:868:0x10fe  */
        /* JADX WARN: Removed duplicated region for block: B:869:0x1105  */
        /* JADX WARN: Removed duplicated region for block: B:870:0x110c  */
        /* JADX WARN: Removed duplicated region for block: B:871:0x1113  */
        /* JADX WARN: Removed duplicated region for block: B:872:0x111a  */
        /* JADX WARN: Removed duplicated region for block: B:873:0x1121  */
        /* JADX WARN: Removed duplicated region for block: B:874:0x1128  */
        /* JADX WARN: Removed duplicated region for block: B:875:0x112f  */
        /* JADX WARN: Removed duplicated region for block: B:876:0x1136  */
        /* JADX WARN: Removed duplicated region for block: B:877:0x113d  */
        /* JADX WARN: Removed duplicated region for block: B:878:0x1144  */
        /* JADX WARN: Removed duplicated region for block: B:879:0x114b  */
        /* JADX WARN: Removed duplicated region for block: B:880:0x1152  */
        /* JADX WARN: Removed duplicated region for block: B:881:0x1159  */
        /* JADX WARN: Removed duplicated region for block: B:882:0x1160  */
        /* JADX WARN: Removed duplicated region for block: B:883:0x1166  */
        /* JADX WARN: Removed duplicated region for block: B:884:0x116c  */
        /* JADX WARN: Removed duplicated region for block: B:885:0x1172  */
        /* JADX WARN: Removed duplicated region for block: B:886:0x1178  */
        /* JADX WARN: Removed duplicated region for block: B:887:0x117e  */
        /* JADX WARN: Removed duplicated region for block: B:888:0x1184  */
        /* JADX WARN: Removed duplicated region for block: B:889:0x118a  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01b1  */
        /* JADX WARN: Removed duplicated region for block: B:890:0x1190  */
        /* JADX WARN: Removed duplicated region for block: B:891:0x1196  */
        /* JADX WARN: Removed duplicated region for block: B:892:0x119c  */
        /* JADX WARN: Removed duplicated region for block: B:893:0x11a2  */
        /* JADX WARN: Removed duplicated region for block: B:894:0x11a8  */
        /* JADX WARN: Removed duplicated region for block: B:895:0x11ae  */
        /* JADX WARN: Removed duplicated region for block: B:896:0x11b4  */
        /* JADX WARN: Removed duplicated region for block: B:897:0x11ba  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x01bf  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x01cd  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x01db  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public a(Context context) {
            Context applicationContext;
            String q10;
            char c10;
            int[] iArr;
            TelephonyManager telephonyManager;
            if (context == null) {
                applicationContext = null;
            } else {
                applicationContext = context.getApplicationContext();
            }
            this.f35101a = applicationContext;
            int i10 = y.f11361a;
            if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                String networkCountryIso = telephonyManager.getNetworkCountryIso();
                if (!TextUtils.isEmpty(networkCountryIso)) {
                    q10 = fe.b.q(networkCountryIso);
                    n0 n0Var = g.f35082n;
                    q10.getClass();
                    c10 = 65535;
                    switch (q10.hashCode()) {
                        case 2083:
                            if (q10.equals("AD")) {
                                c10 = 0;
                                break;
                            }
                            break;
                        case 2084:
                            if (q10.equals("AE")) {
                                c10 = 1;
                                break;
                            }
                            break;
                        case 2085:
                            if (q10.equals("AF")) {
                                c10 = 2;
                                break;
                            }
                            break;
                        case 2086:
                            if (q10.equals("AG")) {
                                c10 = 3;
                                break;
                            }
                            break;
                        case 2088:
                            if (q10.equals("AI")) {
                                c10 = 4;
                                break;
                            }
                            break;
                        case 2091:
                            if (q10.equals("AL")) {
                                c10 = 5;
                                break;
                            }
                            break;
                        case 2092:
                            if (q10.equals("AM")) {
                                c10 = 6;
                                break;
                            }
                            break;
                        case 2094:
                            if (q10.equals("AO")) {
                                c10 = 7;
                                break;
                            }
                            break;
                        case 2096:
                            if (q10.equals("AQ")) {
                                c10 = '\b';
                                break;
                            }
                            break;
                        case 2098:
                            if (q10.equals("AS")) {
                                c10 = '\t';
                                break;
                            }
                            break;
                        case 2099:
                            if (q10.equals("AT")) {
                                c10 = '\n';
                                break;
                            }
                            break;
                        case 2100:
                            if (q10.equals("AU")) {
                                c10 = 11;
                                break;
                            }
                            break;
                        case 2102:
                            if (q10.equals("AW")) {
                                c10 = '\f';
                                break;
                            }
                            break;
                        case 2103:
                            if (q10.equals("AX")) {
                                c10 = '\r';
                                break;
                            }
                            break;
                        case 2105:
                            if (q10.equals("AZ")) {
                                c10 = 14;
                                break;
                            }
                            break;
                        case 2111:
                            if (q10.equals("BA")) {
                                c10 = 15;
                                break;
                            }
                            break;
                        case 2112:
                            if (q10.equals("BB")) {
                                c10 = 16;
                                break;
                            }
                            break;
                        case 2114:
                            if (q10.equals("BD")) {
                                c10 = 17;
                                break;
                            }
                            break;
                        case 2115:
                            if (q10.equals("BE")) {
                                c10 = 18;
                                break;
                            }
                            break;
                        case 2116:
                            if (q10.equals("BF")) {
                                c10 = 19;
                                break;
                            }
                            break;
                        case 2117:
                            if (q10.equals("BG")) {
                                c10 = 20;
                                break;
                            }
                            break;
                        case 2118:
                            if (q10.equals("BH")) {
                                c10 = 21;
                                break;
                            }
                            break;
                        case 2119:
                            if (q10.equals("BI")) {
                                c10 = 22;
                                break;
                            }
                            break;
                        case 2120:
                            if (q10.equals("BJ")) {
                                c10 = 23;
                                break;
                            }
                            break;
                        case 2122:
                            if (q10.equals("BL")) {
                                c10 = 24;
                                break;
                            }
                            break;
                        case 2123:
                            if (q10.equals("BM")) {
                                c10 = 25;
                                break;
                            }
                            break;
                        case 2124:
                            if (q10.equals("BN")) {
                                c10 = 26;
                                break;
                            }
                            break;
                        case 2125:
                            if (q10.equals("BO")) {
                                c10 = 27;
                                break;
                            }
                            break;
                        case 2127:
                            if (q10.equals("BQ")) {
                                c10 = 28;
                                break;
                            }
                            break;
                        case 2128:
                            if (q10.equals("BR")) {
                                c10 = 29;
                                break;
                            }
                            break;
                        case 2129:
                            if (q10.equals("BS")) {
                                c10 = 30;
                                break;
                            }
                            break;
                        case 2130:
                            if (q10.equals("BT")) {
                                c10 = 31;
                                break;
                            }
                            break;
                        case 2133:
                            if (q10.equals("BW")) {
                                c10 = ' ';
                                break;
                            }
                            break;
                        case 2135:
                            if (q10.equals("BY")) {
                                c10 = '!';
                                break;
                            }
                            break;
                        case 2136:
                            if (q10.equals("BZ")) {
                                c10 = '\"';
                                break;
                            }
                            break;
                        case 2142:
                            if (q10.equals("CA")) {
                                c10 = '#';
                                break;
                            }
                            break;
                        case 2145:
                            if (q10.equals("CD")) {
                                c10 = '$';
                                break;
                            }
                            break;
                        case 2147:
                            if (q10.equals("CF")) {
                                c10 = '%';
                                break;
                            }
                            break;
                        case 2148:
                            if (q10.equals("CG")) {
                                c10 = '&';
                                break;
                            }
                            break;
                        case 2149:
                            if (q10.equals("CH")) {
                                c10 = '\'';
                                break;
                            }
                            break;
                        case 2150:
                            if (q10.equals("CI")) {
                                c10 = '(';
                                break;
                            }
                            break;
                        case 2152:
                            if (q10.equals("CK")) {
                                c10 = ')';
                                break;
                            }
                            break;
                        case 2153:
                            if (q10.equals("CL")) {
                                c10 = '*';
                                break;
                            }
                            break;
                        case 2154:
                            if (q10.equals("CM")) {
                                c10 = '+';
                                break;
                            }
                            break;
                        case 2155:
                            if (q10.equals("CN")) {
                                c10 = ',';
                                break;
                            }
                            break;
                        case 2156:
                            if (q10.equals("CO")) {
                                c10 = '-';
                                break;
                            }
                            break;
                        case 2159:
                            if (q10.equals("CR")) {
                                c10 = '.';
                                break;
                            }
                            break;
                        case 2162:
                            if (q10.equals("CU")) {
                                c10 = '/';
                                break;
                            }
                            break;
                        case 2163:
                            if (q10.equals("CV")) {
                                c10 = '0';
                                break;
                            }
                            break;
                        case 2164:
                            if (q10.equals("CW")) {
                                c10 = '1';
                                break;
                            }
                            break;
                        case 2165:
                            if (q10.equals("CX")) {
                                c10 = '2';
                                break;
                            }
                            break;
                        case 2166:
                            if (q10.equals("CY")) {
                                c10 = '3';
                                break;
                            }
                            break;
                        case 2167:
                            if (q10.equals("CZ")) {
                                c10 = '4';
                                break;
                            }
                            break;
                        case 2177:
                            if (q10.equals("DE")) {
                                c10 = '5';
                                break;
                            }
                            break;
                        case 2182:
                            if (q10.equals("DJ")) {
                                c10 = '6';
                                break;
                            }
                            break;
                        case 2183:
                            if (q10.equals("DK")) {
                                c10 = '7';
                                break;
                            }
                            break;
                        case 2185:
                            if (q10.equals("DM")) {
                                c10 = '8';
                                break;
                            }
                            break;
                        case 2187:
                            if (q10.equals("DO")) {
                                c10 = '9';
                                break;
                            }
                            break;
                        case 2198:
                            if (q10.equals("DZ")) {
                                c10 = ':';
                                break;
                            }
                            break;
                        case 2206:
                            if (q10.equals("EC")) {
                                c10 = ';';
                                break;
                            }
                            break;
                        case 2208:
                            if (q10.equals("EE")) {
                                c10 = '<';
                                break;
                            }
                            break;
                        case 2210:
                            if (q10.equals("EG")) {
                                c10 = '=';
                                break;
                            }
                            break;
                        case 2221:
                            if (q10.equals("ER")) {
                                c10 = '>';
                                break;
                            }
                            break;
                        case 2222:
                            if (q10.equals("ES")) {
                                c10 = '?';
                                break;
                            }
                            break;
                        case 2223:
                            if (q10.equals("ET")) {
                                c10 = '@';
                                break;
                            }
                            break;
                        case 2243:
                            if (q10.equals("FI")) {
                                c10 = 'A';
                                break;
                            }
                            break;
                        case 2244:
                            if (q10.equals("FJ")) {
                                c10 = 'B';
                                break;
                            }
                            break;
                        case 2247:
                            if (q10.equals("FM")) {
                                c10 = 'C';
                                break;
                            }
                            break;
                        case 2249:
                            if (q10.equals("FO")) {
                                c10 = 'D';
                                break;
                            }
                            break;
                        case 2252:
                            if (q10.equals("FR")) {
                                c10 = 'E';
                                break;
                            }
                            break;
                        case 2266:
                            if (q10.equals("GA")) {
                                c10 = 'F';
                                break;
                            }
                            break;
                        case 2267:
                            if (q10.equals("GB")) {
                                c10 = 'G';
                                break;
                            }
                            break;
                        case 2269:
                            if (q10.equals("GD")) {
                                c10 = 'H';
                                break;
                            }
                            break;
                        case 2270:
                            if (q10.equals("GE")) {
                                c10 = 'I';
                                break;
                            }
                            break;
                        case 2271:
                            if (q10.equals("GF")) {
                                c10 = 'J';
                                break;
                            }
                            break;
                        case 2272:
                            if (q10.equals("GG")) {
                                c10 = 'K';
                                break;
                            }
                            break;
                        case 2273:
                            if (q10.equals("GH")) {
                                c10 = 'L';
                                break;
                            }
                            break;
                        case 2274:
                            if (q10.equals("GI")) {
                                c10 = 'M';
                                break;
                            }
                            break;
                        case 2277:
                            if (q10.equals("GL")) {
                                c10 = 'N';
                                break;
                            }
                            break;
                        case 2278:
                            if (q10.equals("GM")) {
                                c10 = 'O';
                                break;
                            }
                            break;
                        case 2279:
                            if (q10.equals("GN")) {
                                c10 = 'P';
                                break;
                            }
                            break;
                        case 2281:
                            if (q10.equals("GP")) {
                                c10 = 'Q';
                                break;
                            }
                            break;
                        case 2282:
                            if (q10.equals("GQ")) {
                                c10 = 'R';
                                break;
                            }
                            break;
                        case 2283:
                            if (q10.equals("GR")) {
                                c10 = 'S';
                                break;
                            }
                            break;
                        case 2285:
                            if (q10.equals("GT")) {
                                c10 = 'T';
                                break;
                            }
                            break;
                        case 2286:
                            if (q10.equals("GU")) {
                                c10 = 'U';
                                break;
                            }
                            break;
                        case 2288:
                            if (q10.equals("GW")) {
                                c10 = 'V';
                                break;
                            }
                            break;
                        case 2290:
                            if (q10.equals("GY")) {
                                c10 = 'W';
                                break;
                            }
                            break;
                        case 2307:
                            if (q10.equals("HK")) {
                                c10 = 'X';
                                break;
                            }
                            break;
                        case 2310:
                            if (q10.equals("HN")) {
                                c10 = 'Y';
                                break;
                            }
                            break;
                        case 2314:
                            if (q10.equals("HR")) {
                                c10 = 'Z';
                                break;
                            }
                            break;
                        case 2316:
                            if (q10.equals("HT")) {
                                c10 = '[';
                                break;
                            }
                            break;
                        case 2317:
                            if (q10.equals("HU")) {
                                c10 = '\\';
                                break;
                            }
                            break;
                        case 2331:
                            if (q10.equals("ID")) {
                                c10 = ']';
                                break;
                            }
                            break;
                        case 2332:
                            if (q10.equals("IE")) {
                                c10 = '^';
                                break;
                            }
                            break;
                        case 2339:
                            if (q10.equals("IL")) {
                                c10 = '_';
                                break;
                            }
                            break;
                        case 2340:
                            if (q10.equals("IM")) {
                                c10 = '`';
                                break;
                            }
                            break;
                        case 2341:
                            if (q10.equals("IN")) {
                                c10 = 'a';
                                break;
                            }
                            break;
                        case 2342:
                            if (q10.equals("IO")) {
                                c10 = 'b';
                                break;
                            }
                            break;
                        case 2344:
                            if (q10.equals("IQ")) {
                                c10 = 'c';
                                break;
                            }
                            break;
                        case 2345:
                            if (q10.equals("IR")) {
                                c10 = 'd';
                                break;
                            }
                            break;
                        case 2346:
                            if (q10.equals("IS")) {
                                c10 = 'e';
                                break;
                            }
                            break;
                        case 2347:
                            if (q10.equals("IT")) {
                                c10 = 'f';
                                break;
                            }
                            break;
                        case 2363:
                            if (q10.equals("JE")) {
                                c10 = 'g';
                                break;
                            }
                            break;
                        case 2371:
                            if (q10.equals("JM")) {
                                c10 = 'h';
                                break;
                            }
                            break;
                        case 2373:
                            if (q10.equals("JO")) {
                                c10 = 'i';
                                break;
                            }
                            break;
                        case 2374:
                            if (q10.equals("JP")) {
                                c10 = 'j';
                                break;
                            }
                            break;
                        case 2394:
                            if (q10.equals("KE")) {
                                c10 = 'k';
                                break;
                            }
                            break;
                        case 2396:
                            if (q10.equals("KG")) {
                                c10 = 'l';
                                break;
                            }
                            break;
                        case 2397:
                            if (q10.equals("KH")) {
                                c10 = 'm';
                                break;
                            }
                            break;
                        case 2398:
                            if (q10.equals("KI")) {
                                c10 = 'n';
                                break;
                            }
                            break;
                        case 2402:
                            if (q10.equals("KM")) {
                                c10 = 'o';
                                break;
                            }
                            break;
                        case 2403:
                            if (q10.equals("KN")) {
                                c10 = 'p';
                                break;
                            }
                            break;
                        case 2407:
                            if (q10.equals("KR")) {
                                c10 = 'q';
                                break;
                            }
                            break;
                        case 2412:
                            if (q10.equals("KW")) {
                                c10 = 'r';
                                break;
                            }
                            break;
                        case 2414:
                            if (q10.equals("KY")) {
                                c10 = 's';
                                break;
                            }
                            break;
                        case 2415:
                            if (q10.equals("KZ")) {
                                c10 = 't';
                                break;
                            }
                            break;
                        case 2421:
                            if (q10.equals("LA")) {
                                c10 = 'u';
                                break;
                            }
                            break;
                        case 2422:
                            if (q10.equals("LB")) {
                                c10 = 'v';
                                break;
                            }
                            break;
                        case 2423:
                            if (q10.equals("LC")) {
                                c10 = 'w';
                                break;
                            }
                            break;
                        case 2429:
                            if (q10.equals("LI")) {
                                c10 = 'x';
                                break;
                            }
                            break;
                        case 2431:
                            if (q10.equals("LK")) {
                                c10 = 'y';
                                break;
                            }
                            break;
                        case 2438:
                            if (q10.equals("LR")) {
                                c10 = 'z';
                                break;
                            }
                            break;
                        case 2439:
                            if (q10.equals("LS")) {
                                c10 = '{';
                                break;
                            }
                            break;
                        case 2440:
                            if (q10.equals("LT")) {
                                c10 = '|';
                                break;
                            }
                            break;
                        case 2441:
                            if (q10.equals("LU")) {
                                c10 = '}';
                                break;
                            }
                            break;
                        case 2442:
                            if (q10.equals("LV")) {
                                c10 = '~';
                                break;
                            }
                            break;
                        case 2445:
                            if (q10.equals("LY")) {
                                c10 = 127;
                                break;
                            }
                            break;
                        case 2452:
                            if (q10.equals("MA")) {
                                c10 = 128;
                                break;
                            }
                            break;
                        case 2454:
                            if (q10.equals("MC")) {
                                c10 = 129;
                                break;
                            }
                            break;
                        case 2455:
                            if (q10.equals("MD")) {
                                c10 = 130;
                                break;
                            }
                            break;
                        case 2456:
                            if (q10.equals("ME")) {
                                c10 = 131;
                                break;
                            }
                            break;
                        case 2457:
                            if (q10.equals("MF")) {
                                c10 = 132;
                                break;
                            }
                            break;
                        case 2458:
                            if (q10.equals("MG")) {
                                c10 = 133;
                                break;
                            }
                            break;
                        case 2459:
                            if (q10.equals("MH")) {
                                c10 = 134;
                                break;
                            }
                            break;
                        case 2462:
                            if (q10.equals("MK")) {
                                c10 = 135;
                                break;
                            }
                            break;
                        case 2463:
                            if (q10.equals("ML")) {
                                c10 = 136;
                                break;
                            }
                            break;
                        case 2464:
                            if (q10.equals("MM")) {
                                c10 = 137;
                                break;
                            }
                            break;
                        case 2465:
                            if (q10.equals("MN")) {
                                c10 = 138;
                                break;
                            }
                            break;
                        case 2466:
                            if (q10.equals("MO")) {
                                c10 = 139;
                                break;
                            }
                            break;
                        case 2467:
                            if (q10.equals("MP")) {
                                c10 = 140;
                                break;
                            }
                            break;
                        case 2468:
                            if (q10.equals("MQ")) {
                                c10 = 141;
                                break;
                            }
                            break;
                        case 2469:
                            if (q10.equals("MR")) {
                                c10 = 142;
                                break;
                            }
                            break;
                        case 2470:
                            if (q10.equals("MS")) {
                                c10 = 143;
                                break;
                            }
                            break;
                        case 2471:
                            if (q10.equals("MT")) {
                                c10 = 144;
                                break;
                            }
                            break;
                        case 2472:
                            if (q10.equals("MU")) {
                                c10 = 145;
                                break;
                            }
                            break;
                        case 2473:
                            if (q10.equals("MV")) {
                                c10 = 146;
                                break;
                            }
                            break;
                        case 2474:
                            if (q10.equals("MW")) {
                                c10 = 147;
                                break;
                            }
                            break;
                        case 2475:
                            if (q10.equals("MX")) {
                                c10 = 148;
                                break;
                            }
                            break;
                        case 2476:
                            if (q10.equals("MY")) {
                                c10 = 149;
                                break;
                            }
                            break;
                        case 2477:
                            if (q10.equals("MZ")) {
                                c10 = 150;
                                break;
                            }
                            break;
                        case 2483:
                            if (q10.equals("NA")) {
                                c10 = 151;
                                break;
                            }
                            break;
                        case 2485:
                            if (q10.equals("NC")) {
                                c10 = 152;
                                break;
                            }
                            break;
                        case 2487:
                            if (q10.equals("NE")) {
                                c10 = 153;
                                break;
                            }
                            break;
                        case 2489:
                            if (q10.equals("NG")) {
                                c10 = 154;
                                break;
                            }
                            break;
                        case 2491:
                            if (q10.equals("NI")) {
                                c10 = 155;
                                break;
                            }
                            break;
                        case 2494:
                            if (q10.equals("NL")) {
                                c10 = 156;
                                break;
                            }
                            break;
                        case 2497:
                            if (q10.equals("NO")) {
                                c10 = 157;
                                break;
                            }
                            break;
                        case 2498:
                            if (q10.equals("NP")) {
                                c10 = 158;
                                break;
                            }
                            break;
                        case 2500:
                            if (q10.equals("NR")) {
                                c10 = 159;
                                break;
                            }
                            break;
                        case 2503:
                            if (q10.equals("NU")) {
                                c10 = 160;
                                break;
                            }
                            break;
                        case 2508:
                            if (q10.equals("NZ")) {
                                c10 = 161;
                                break;
                            }
                            break;
                        case 2526:
                            if (q10.equals("OM")) {
                                c10 = 162;
                                break;
                            }
                            break;
                        case 2545:
                            if (q10.equals("PA")) {
                                c10 = 163;
                                break;
                            }
                            break;
                        case 2549:
                            if (q10.equals("PE")) {
                                c10 = 164;
                                break;
                            }
                            break;
                        case 2550:
                            if (q10.equals("PF")) {
                                c10 = 165;
                                break;
                            }
                            break;
                        case 2551:
                            if (q10.equals("PG")) {
                                c10 = 166;
                                break;
                            }
                            break;
                        case 2552:
                            if (q10.equals("PH")) {
                                c10 = 167;
                                break;
                            }
                            break;
                        case 2555:
                            if (q10.equals("PK")) {
                                c10 = 168;
                                break;
                            }
                            break;
                        case 2556:
                            if (q10.equals("PL")) {
                                c10 = 169;
                                break;
                            }
                            break;
                        case 2557:
                            if (q10.equals("PM")) {
                                c10 = 170;
                                break;
                            }
                            break;
                        case 2562:
                            if (q10.equals("PR")) {
                                c10 = 171;
                                break;
                            }
                            break;
                        case 2563:
                            if (q10.equals("PS")) {
                                c10 = 172;
                                break;
                            }
                            break;
                        case 2564:
                            if (q10.equals("PT")) {
                                c10 = 173;
                                break;
                            }
                            break;
                        case 2567:
                            if (q10.equals("PW")) {
                                c10 = 174;
                                break;
                            }
                            break;
                        case 2569:
                            if (q10.equals("PY")) {
                                c10 = 175;
                                break;
                            }
                            break;
                        case 2576:
                            if (q10.equals("QA")) {
                                c10 = 176;
                                break;
                            }
                            break;
                        case 2611:
                            if (q10.equals("RE")) {
                                c10 = 177;
                                break;
                            }
                            break;
                        case 2621:
                            if (q10.equals("RO")) {
                                c10 = 178;
                                break;
                            }
                            break;
                        case 2625:
                            if (q10.equals("RS")) {
                                c10 = 179;
                                break;
                            }
                            break;
                        case 2627:
                            if (q10.equals("RU")) {
                                c10 = 180;
                                break;
                            }
                            break;
                        case 2629:
                            if (q10.equals("RW")) {
                                c10 = 181;
                                break;
                            }
                            break;
                        case 2638:
                            if (q10.equals("SA")) {
                                c10 = 182;
                                break;
                            }
                            break;
                        case 2639:
                            if (q10.equals("SB")) {
                                c10 = 183;
                                break;
                            }
                            break;
                        case 2640:
                            if (q10.equals("SC")) {
                                c10 = 184;
                                break;
                            }
                            break;
                        case 2641:
                            if (q10.equals("SD")) {
                                c10 = 185;
                                break;
                            }
                            break;
                        case 2642:
                            if (q10.equals("SE")) {
                                c10 = 186;
                                break;
                            }
                            break;
                        case 2644:
                            if (q10.equals("SG")) {
                                c10 = 187;
                                break;
                            }
                            break;
                        case 2645:
                            if (q10.equals("SH")) {
                                c10 = 188;
                                break;
                            }
                            break;
                        case 2646:
                            if (q10.equals("SI")) {
                                c10 = 189;
                                break;
                            }
                            break;
                        case 2647:
                            if (q10.equals("SJ")) {
                                c10 = 190;
                                break;
                            }
                            break;
                        case 2648:
                            if (q10.equals("SK")) {
                                c10 = 191;
                                break;
                            }
                            break;
                        case 2649:
                            if (q10.equals("SL")) {
                                c10 = 192;
                                break;
                            }
                            break;
                        case 2650:
                            if (q10.equals("SM")) {
                                c10 = 193;
                                break;
                            }
                            break;
                        case 2651:
                            if (q10.equals("SN")) {
                                c10 = 194;
                                break;
                            }
                            break;
                        case 2652:
                            if (q10.equals("SO")) {
                                c10 = 195;
                                break;
                            }
                            break;
                        case 2655:
                            if (q10.equals("SR")) {
                                c10 = 196;
                                break;
                            }
                            break;
                        case 2656:
                            if (q10.equals("SS")) {
                                c10 = 197;
                                break;
                            }
                            break;
                        case 2657:
                            if (q10.equals("ST")) {
                                c10 = 198;
                                break;
                            }
                            break;
                        case 2659:
                            if (q10.equals("SV")) {
                                c10 = 199;
                                break;
                            }
                            break;
                        case 2661:
                            if (q10.equals("SX")) {
                                c10 = 200;
                                break;
                            }
                            break;
                        case 2662:
                            if (q10.equals("SY")) {
                                c10 = 201;
                                break;
                            }
                            break;
                        case 2663:
                            if (q10.equals("SZ")) {
                                c10 = 202;
                                break;
                            }
                            break;
                        case 2671:
                            if (q10.equals("TC")) {
                                c10 = 203;
                                break;
                            }
                            break;
                        case 2672:
                            if (q10.equals("TD")) {
                                c10 = 204;
                                break;
                            }
                            break;
                        case 2675:
                            if (q10.equals("TG")) {
                                c10 = 205;
                                break;
                            }
                            break;
                        case 2676:
                            if (q10.equals("TH")) {
                                c10 = 206;
                                break;
                            }
                            break;
                        case 2678:
                            if (q10.equals("TJ")) {
                                c10 = 207;
                                break;
                            }
                            break;
                        case 2679:
                            if (q10.equals("TK")) {
                                c10 = 208;
                                break;
                            }
                            break;
                        case 2680:
                            if (q10.equals("TL")) {
                                c10 = 209;
                                break;
                            }
                            break;
                        case 2681:
                            if (q10.equals("TM")) {
                                c10 = 210;
                                break;
                            }
                            break;
                        case 2682:
                            if (q10.equals("TN")) {
                                c10 = 211;
                                break;
                            }
                            break;
                        case 2683:
                            if (q10.equals("TO")) {
                                c10 = 212;
                                break;
                            }
                            break;
                        case 2686:
                            if (q10.equals("TR")) {
                                c10 = 213;
                                break;
                            }
                            break;
                        case 2688:
                            if (q10.equals("TT")) {
                                c10 = 214;
                                break;
                            }
                            break;
                        case 2690:
                            if (q10.equals("TV")) {
                                c10 = 215;
                                break;
                            }
                            break;
                        case 2691:
                            if (q10.equals("TW")) {
                                c10 = 216;
                                break;
                            }
                            break;
                        case 2694:
                            if (q10.equals("TZ")) {
                                c10 = 217;
                                break;
                            }
                            break;
                        case 2700:
                            if (q10.equals("UA")) {
                                c10 = 218;
                                break;
                            }
                            break;
                        case 2706:
                            if (q10.equals("UG")) {
                                c10 = 219;
                                break;
                            }
                            break;
                        case 2718:
                            if (q10.equals("US")) {
                                c10 = 220;
                                break;
                            }
                            break;
                        case 2724:
                            if (q10.equals("UY")) {
                                c10 = 221;
                                break;
                            }
                            break;
                        case 2725:
                            if (q10.equals("UZ")) {
                                c10 = 222;
                                break;
                            }
                            break;
                        case 2731:
                            if (q10.equals("VA")) {
                                c10 = 223;
                                break;
                            }
                            break;
                        case 2733:
                            if (q10.equals("VC")) {
                                c10 = 224;
                                break;
                            }
                            break;
                        case 2735:
                            if (q10.equals("VE")) {
                                c10 = 225;
                                break;
                            }
                            break;
                        case 2737:
                            if (q10.equals("VG")) {
                                c10 = 226;
                                break;
                            }
                            break;
                        case 2739:
                            if (q10.equals("VI")) {
                                c10 = 227;
                                break;
                            }
                            break;
                        case 2744:
                            if (q10.equals("VN")) {
                                c10 = 228;
                                break;
                            }
                            break;
                        case 2751:
                            if (q10.equals("VU")) {
                                c10 = 229;
                                break;
                            }
                            break;
                        case 2767:
                            if (q10.equals("WF")) {
                                c10 = 230;
                                break;
                            }
                            break;
                        case 2780:
                            if (q10.equals("WS")) {
                                c10 = 231;
                                break;
                            }
                            break;
                        case 2803:
                            if (q10.equals("XK")) {
                                c10 = 232;
                                break;
                            }
                            break;
                        case 2828:
                            if (q10.equals("YE")) {
                                c10 = 233;
                                break;
                            }
                            break;
                        case 2843:
                            if (q10.equals("YT")) {
                                c10 = 234;
                                break;
                            }
                            break;
                        case 2855:
                            if (q10.equals("ZA")) {
                                c10 = 235;
                                break;
                            }
                            break;
                        case 2867:
                            if (q10.equals("ZM")) {
                                c10 = 236;
                                break;
                            }
                            break;
                        case 2877:
                            if (q10.equals("ZW")) {
                                c10 = 237;
                                break;
                            }
                            break;
                    }
                    switch (c10) {
                        case 0:
                        case '1':
                            iArr = new int[]{2, 2, 0, 0, 2, 2};
                            break;
                        case 1:
                            iArr = new int[]{1, 4, 3, 4, 4, 2};
                            break;
                        case 2:
                        case 166:
                            iArr = new int[]{4, 3, 3, 3, 2, 2};
                            break;
                        case 3:
                            iArr = new int[]{2, 4, 3, 4, 2, 2};
                            break;
                        case 4:
                        case 16:
                        case 25:
                        case 28:
                        case '8':
                        case 'D':
                            iArr = new int[]{0, 2, 0, 0, 2, 2};
                            break;
                        case 5:
                            iArr = new int[]{1, 1, 1, 3, 2, 2};
                            break;
                        case 6:
                            iArr = new int[]{2, 3, 2, 3, 2, 2};
                            break;
                        case 7:
                            iArr = new int[]{4, 4, 4, 3, 2, 2};
                            break;
                        case '\b':
                        case '>':
                        case 188:
                            iArr = new int[]{4, 2, 2, 2, 2, 2};
                            break;
                        case '\t':
                            iArr = new int[]{2, 2, 3, 3, 2, 2};
                            break;
                        case '\n':
                            iArr = new int[]{1, 2, 1, 4, 1, 4};
                            break;
                        case 11:
                            iArr = new int[]{0, 2, 1, 1, 3, 0};
                            break;
                        case '\f':
                        case 'U':
                            iArr = new int[]{1, 2, 4, 4, 2, 2};
                            break;
                        case '\r':
                        case '2':
                        case 'x':
                        case 140:
                        case 143:
                        case 170:
                        case 193:
                        case 223:
                            iArr = new int[]{0, 2, 2, 2, 2, 2};
                            break;
                        case 14:
                        case 19:
                        case ':':
                            iArr = new int[]{3, 3, 4, 4, 2, 2};
                            break;
                        case 15:
                        case '^':
                            iArr = new int[]{1, 1, 1, 1, 2, 2};
                            break;
                        case 17:
                        case 't':
                            iArr = new int[]{2, 1, 2, 2, 2, 2};
                            break;
                        case 18:
                            iArr = new int[]{0, 1, 4, 4, 3, 2};
                            break;
                        case 20:
                        case '?':
                        case 'S':
                        case 189:
                            iArr = new int[]{0, 0, 0, 0, 1, 2};
                            break;
                        case 21:
                            iArr = new int[]{1, 3, 1, 4, 4, 2};
                            break;
                        case 22:
                        case '[':
                        case 133:
                        case 153:
                        case 204:
                        case 225:
                        case 233:
                            iArr = new int[]{4, 4, 4, 4, 2, 2};
                            break;
                        case 23:
                            iArr = new int[]{4, 4, 2, 3, 2, 2};
                            break;
                        case 24:
                        case 132:
                        case 175:
                            iArr = new int[]{1, 2, 2, 2, 2, 2};
                            break;
                        case 26:
                            iArr = new int[]{3, 2, 0, 1, 2, 2};
                            break;
                        case 27:
                            iArr = new int[]{1, 2, 3, 2, 2, 2};
                            break;
                        case 29:
                            iArr = new int[]{1, 1, 2, 1, 1, 0};
                            break;
                        case 30:
                        case 'v':
                            iArr = new int[]{3, 2, 1, 2, 2, 2};
                            break;
                        case 31:
                        case 150:
                        case 231:
                            iArr = new int[]{3, 1, 2, 1, 2, 2};
                            break;
                        case ' ':
                            iArr = new int[]{3, 2, 1, 0, 2, 2};
                            break;
                        case '!':
                            iArr = new int[]{1, 1, 2, 3, 2, 2};
                            break;
                        case '\"':
                        case ')':
                            iArr = new int[]{2, 2, 2, 1, 2, 2};
                            break;
                        case '#':
                            iArr = new int[]{0, 2, 3, 3, 3, 3};
                            break;
                        case '$':
                        case 'o':
                            iArr = new int[]{4, 3, 3, 2, 2, 2};
                            break;
                        case '%':
                        case 183:
                            iArr = new int[]{4, 2, 4, 2, 2, 2};
                            break;
                        case '&':
                        case 'L':
                            iArr = new int[]{3, 3, 3, 3, 2, 2};
                            break;
                        case '\'':
                            iArr = new int[]{0, 0, 0, 0, 0, 3};
                            break;
                        case '(':
                        case '=':
                            iArr = new int[]{3, 4, 3, 3, 2, 2};
                            break;
                        case '*':
                            iArr = new int[]{1, 1, 2, 1, 3, 2};
                            break;
                        case '+':
                            iArr = new int[]{4, 3, 3, 4, 2, 2};
                            break;
                        case ',':
                            iArr = new int[]{2, 0, 4, 3, 3, 1};
                            break;
                        case '-':
                            iArr = new int[]{2, 3, 4, 2, 2, 2};
                            break;
                        case '.':
                            iArr = new int[]{2, 4, 4, 4, 2, 2};
                            break;
                        case '/':
                        case 'n':
                            iArr = new int[]{4, 2, 4, 3, 2, 2};
                            break;
                        case '0':
                            iArr = new int[]{2, 3, 0, 1, 2, 2};
                            break;
                        case '3':
                        case 'Z':
                        case '~':
                            iArr = new int[]{1, 0, 0, 0, 0, 2};
                            break;
                        case '4':
                            iArr = new int[]{0, 0, 2, 0, 1, 2};
                            break;
                        case '5':
                            iArr = new int[]{0, 1, 3, 2, 2, 2};
                            break;
                        case '6':
                        case 201:
                        case 207:
                            iArr = new int[]{4, 3, 4, 4, 2, 2};
                            break;
                        case '7':
                        case '<':
                        case '\\':
                        case '|':
                        case 144:
                            iArr = new int[]{0, 0, 0, 0, 0, 2};
                            break;
                        case '9':
                            iArr = new int[]{3, 4, 4, 4, 4, 2};
                            break;
                        case ';':
                            iArr = new int[]{1, 3, 2, 1, 2, 2};
                            break;
                        case '@':
                        case 194:
                            iArr = new int[]{4, 4, 3, 2, 2, 2};
                            break;
                        case 'A':
                            iArr = new int[]{0, 0, 0, 2, 0, 2};
                            break;
                        case 'B':
                            iArr = new int[]{3, 1, 2, 3, 2, 2};
                            break;
                        case 'C':
                            iArr = new int[]{4, 2, 3, 0, 2, 2};
                            break;
                        case 'E':
                            iArr = new int[]{1, 1, 2, 1, 1, 2};
                            break;
                        case 'F':
                        case 205:
                            iArr = new int[]{3, 4, 1, 0, 2, 2};
                            break;
                        case 'G':
                            iArr = new int[]{0, 1, 1, 2, 1, 2};
                            break;
                        case 'H':
                        case 'p':
                        case 's':
                        case 'w':
                        case HttpStatus.HTTP_OK /* 200 */:
                        case 224:
                            iArr = new int[]{1, 2, 0, 0, 2, 2};
                            break;
                        case 'I':
                            iArr = new int[]{1, 0, 0, 2, 2, 2};
                            break;
                        case 'J':
                        case 168:
                        case 192:
                            iArr = new int[]{3, 2, 3, 3, 2, 2};
                            break;
                        case 'K':
                            iArr = new int[]{0, 2, 1, 0, 2, 2};
                            break;
                        case 'M':
                        case 'g':
                            iArr = new int[]{1, 2, 0, 1, 2, 2};
                            break;
                        case 'N':
                        case 208:
                            iArr = new int[]{2, 2, 2, 4, 2, 2};
                            break;
                        case 'O':
                            iArr = new int[]{4, 3, 2, 4, 2, 2};
                            break;
                        case 'P':
                            iArr = new int[]{4, 4, 4, 2, 2, 2};
                            break;
                        case 'Q':
                            iArr = new int[]{3, 1, 1, 3, 2, 2};
                            break;
                        case 'R':
                            iArr = new int[]{4, 4, 3, 3, 2, 2};
                            break;
                        case 'T':
                            iArr = new int[]{2, 2, 2, 1, 1, 2};
                            break;
                        case 'V':
                            iArr = new int[]{4, 4, 2, 2, 2, 2};
                            break;
                        case 'W':
                            iArr = new int[]{3, 0, 1, 1, 2, 2};
                            break;
                        case 'X':
                            iArr = new int[]{0, 1, 1, 3, 2, 0};
                            break;
                        case 'Y':
                            iArr = new int[]{3, 3, 2, 2, 2, 2};
                            break;
                        case ']':
                            iArr = new int[]{3, 1, 1, 2, 3, 2};
                            break;
                        case '_':
                            iArr = new int[]{1, 2, 2, 3, 4, 2};
                            break;
                        case '`':
                            iArr = new int[]{0, 2, 0, 1, 2, 2};
                            break;
                        case 'a':
                            iArr = new int[]{1, 1, 2, 1, 2, 1};
                            break;
                        case 'b':
                        case 215:
                        case 230:
                            iArr = new int[]{4, 2, 2, 4, 2, 2};
                            break;
                        case 'c':
                        case 190:
                            iArr = new int[]{3, 2, 2, 2, 2, 2};
                            break;
                        case 'd':
                            iArr = new int[]{4, 2, 3, 3, 4, 2};
                            break;
                        case 'e':
                            iArr = new int[]{0, 0, 1, 0, 0, 2};
                            break;
                        case 'f':
                            iArr = new int[]{0, 0, 1, 1, 1, 2};
                            break;
                        case 'h':
                            iArr = new int[]{2, 4, 2, 1, 2, 2};
                            break;
                        case 'i':
                            iArr = new int[]{2, 0, 1, 1, 2, 2};
                            break;
                        case 'j':
                            iArr = new int[]{0, 3, 3, 3, 4, 4};
                            break;
                        case 'k':
                            iArr = new int[]{3, 2, 2, 1, 2, 2};
                            break;
                        case 'l':
                        case 141:
                            iArr = new int[]{2, 1, 1, 2, 2, 2};
                            break;
                        case 'm':
                            iArr = new int[]{1, 0, 4, 2, 2, 2};
                            break;
                        case 'q':
                            iArr = new int[]{0, 2, 2, 4, 4, 4};
                            break;
                        case 'r':
                            iArr = new int[]{1, 0, 1, 0, 0, 2};
                            break;
                        case 'u':
                            iArr = new int[]{1, 2, 1, 3, 2, 2};
                            break;
                        case 'y':
                            iArr = new int[]{3, 2, 3, 4, 4, 2};
                            break;
                        case 'z':
                            iArr = new int[]{3, 4, 3, 4, 2, 2};
                            break;
                        case '{':
                        case 219:
                            iArr = new int[]{3, 3, 3, 2, 2, 2};
                            break;
                        case '}':
                            iArr = new int[]{1, 1, 4, 2, 0, 2};
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 127 */:
                        case 212:
                        case 237:
                            iArr = new int[]{3, 2, 4, 3, 2, 2};
                            break;
                        case 128:
                            iArr = new int[]{3, 3, 2, 1, 2, 2};
                            break;
                        case 129:
                            iArr = new int[]{0, 2, 2, 0, 2, 2};
                            break;
                        case 130:
                            iArr = new int[]{1, 0, 0, 0, 2, 2};
                            break;
                        case 131:
                            iArr = new int[]{2, 0, 0, 1, 1, 2};
                            break;
                        case 134:
                            iArr = new int[]{4, 2, 1, 3, 2, 2};
                            break;
                        case 135:
                            iArr = new int[]{2, 0, 0, 1, 3, 2};
                            break;
                        case 136:
                        case 217:
                            iArr = new int[]{3, 4, 2, 2, 2, 2};
                            break;
                        case 137:
                            iArr = new int[]{2, 2, 2, 3, 4, 2};
                            break;
                        case 138:
                            iArr = new int[]{2, 0, 1, 2, 2, 2};
                            break;
                        case 139:
                            iArr = new int[]{0, 2, 4, 4, 4, 2};
                            break;
                        case 142:
                            iArr = new int[]{4, 2, 3, 4, 2, 2};
                            break;
                        case 145:
                        case 182:
                            iArr = new int[]{3, 1, 1, 2, 2, 2};
                            break;
                        case 146:
                            iArr = new int[]{3, 4, 1, 3, 3, 2};
                            break;
                        case 147:
                            iArr = new int[]{4, 2, 3, 3, 2, 2};
                            break;
                        case 148:
                            iArr = new int[]{3, 4, 4, 4, 2, 2};
                            break;
                        case 149:
                            iArr = new int[]{1, 0, 4, 1, 2, 2};
                            break;
                        case 151:
                            iArr = new int[]{3, 4, 3, 2, 2, 2};
                            break;
                        case 152:
                            iArr = new int[]{3, 2, 3, 4, 2, 2};
                            break;
                        case 154:
                            iArr = new int[]{3, 4, 2, 1, 2, 2};
                            break;
                        case 155:
                            iArr = new int[]{2, 3, 4, 3, 2, 2};
                            break;
                        case 156:
                            iArr = new int[]{0, 2, 3, 3, 0, 4};
                            break;
                        case 157:
                            iArr = new int[]{0, 1, 2, 1, 1, 2};
                            break;
                        case 158:
                            iArr = new int[]{2, 1, 4, 3, 2, 2};
                            break;
                        case 159:
                            iArr = new int[]{4, 0, 3, 2, 2, 2};
                            break;
                        case 160:
                            iArr = new int[]{4, 2, 2, 1, 2, 2};
                            break;
                        case 161:
                            iArr = new int[]{1, 0, 2, 2, 4, 2};
                            break;
                        case 162:
                            iArr = new int[]{2, 3, 1, 3, 4, 2};
                            break;
                        case 163:
                            iArr = new int[]{2, 3, 3, 3, 2, 2};
                            break;
                        case 164:
                            iArr = new int[]{1, 2, 4, 4, 3, 2};
                            break;
                        case 165:
                        case 199:
                            iArr = new int[]{2, 3, 3, 1, 2, 2};
                            break;
                        case 167:
                            iArr = new int[]{2, 1, 3, 2, 2, 0};
                            break;
                        case 169:
                            iArr = new int[]{2, 1, 2, 2, 4, 2};
                            break;
                        case 171:
                            iArr = new int[]{2, 0, 2, 0, 2, 1};
                            break;
                        case 172:
                            iArr = new int[]{3, 4, 1, 4, 2, 2};
                            break;
                        case 173:
                            iArr = new int[]{1, 0, 0, 0, 1, 2};
                            break;
                        case 174:
                            iArr = new int[]{2, 2, 4, 2, 2, 2};
                            break;
                        case 176:
                            iArr = new int[]{1, 4, 4, 4, 4, 2};
                            break;
                        case 177:
                            iArr = new int[]{1, 2, 2, 3, 1, 2};
                            break;
                        case 178:
                            iArr = new int[]{0, 0, 1, 2, 1, 2};
                            break;
                        case 179:
                            iArr = new int[]{2, 0, 0, 0, 2, 2};
                            break;
                        case 180:
                            iArr = new int[]{1, 0, 0, 0, 3, 3};
                            break;
                        case 181:
                            iArr = new int[]{3, 3, 1, 0, 2, 2};
                            break;
                        case 184:
                            iArr = new int[]{4, 3, 1, 1, 2, 2};
                            break;
                        case 185:
                            iArr = new int[]{4, 3, 4, 2, 2, 2};
                            break;
                        case 186:
                            iArr = new int[]{0, 1, 1, 1, 0, 2};
                            break;
                        case 187:
                            iArr = new int[]{2, 3, 3, 3, 3, 3};
                            break;
                        case 191:
                            iArr = new int[]{1, 1, 1, 1, 3, 2};
                            break;
                        case 195:
                            iArr = new int[]{3, 2, 2, 4, 4, 2};
                            break;
                        case 196:
                            iArr = new int[]{2, 4, 3, 0, 2, 2};
                            break;
                        case 197:
                        case 210:
                            iArr = new int[]{4, 2, 2, 3, 2, 2};
                            break;
                        case 198:
                            iArr = new int[]{2, 2, 1, 2, 2, 2};
                            break;
                        case 202:
                            iArr = new int[]{4, 4, 3, 4, 2, 2};
                            break;
                        case 203:
                            iArr = new int[]{2, 2, 1, 3, 2, 2};
                            break;
                        case 206:
                            iArr = new int[]{0, 1, 2, 1, 2, 2};
                            break;
                        case 209:
                            iArr = new int[]{4, 2, 4, 4, 2, 2};
                            break;
                        case 211:
                        case 221:
                            iArr = new int[]{2, 1, 1, 1, 2, 2};
                            break;
                        case 213:
                            iArr = new int[]{1, 0, 0, 1, 3, 2};
                            break;
                        case 214:
                            iArr = new int[]{1, 4, 0, 0, 2, 2};
                            break;
                        case 216:
                            iArr = new int[]{0, 2, 0, 0, 0, 0};
                            break;
                        case 218:
                            iArr = new int[]{0, 1, 1, 2, 4, 2};
                            break;
                        case 220:
                            iArr = new int[]{1, 1, 4, 1, 3, 1};
                            break;
                        case 222:
                            iArr = new int[]{2, 2, 3, 4, 3, 2};
                            break;
                        case 226:
                            iArr = new int[]{2, 2, 0, 1, 2, 2};
                            break;
                        case 227:
                            iArr = new int[]{0, 2, 1, 2, 2, 2};
                            break;
                        case 228:
                            iArr = new int[]{0, 0, 1, 2, 2, 1};
                            break;
                        case 229:
                            iArr = new int[]{4, 3, 3, 1, 2, 2};
                            break;
                        case 232:
                            iArr = new int[]{1, 2, 1, 1, 2, 2};
                            break;
                        case 234:
                            iArr = new int[]{2, 3, 3, 4, 2, 2};
                            break;
                        case 235:
                            iArr = new int[]{2, 3, 2, 1, 2, 2};
                            break;
                        case 236:
                            iArr = new int[]{4, 4, 4, 3, 3, 2};
                            break;
                        default:
                            iArr = new int[]{2, 2, 2, 2, 2, 2};
                            break;
                    }
                    HashMap hashMap = new HashMap(8);
                    hashMap.put(0, 1000000L);
                    n0 n0Var2 = g.f35082n;
                    hashMap.put(2, (Long) n0Var2.get(iArr[0]));
                    hashMap.put(3, (Long) g.f35083o.get(iArr[1]));
                    hashMap.put(4, (Long) g.f35084p.get(iArr[2]));
                    hashMap.put(5, (Long) g.f35085q.get(iArr[3]));
                    hashMap.put(10, (Long) g.f35086r.get(iArr[4]));
                    hashMap.put(9, (Long) g.f35087s.get(iArr[5]));
                    hashMap.put(7, (Long) n0Var2.get(iArr[0]));
                    this.f35102b = hashMap;
                    this.f35103c = 2000;
                    this.f35104d = d2.b.f11299a;
                    this.f35105e = true;
                }
            }
            q10 = fe.b.q(Locale.getDefault().getCountry());
            n0 n0Var3 = g.f35082n;
            q10.getClass();
            c10 = 65535;
            switch (q10.hashCode()) {
                case 2083:
                    break;
                case 2084:
                    break;
                case 2085:
                    break;
                case 2086:
                    break;
                case 2088:
                    break;
                case 2091:
                    break;
                case 2092:
                    break;
                case 2094:
                    break;
                case 2096:
                    break;
                case 2098:
                    break;
                case 2099:
                    break;
                case 2100:
                    break;
                case 2102:
                    break;
                case 2103:
                    break;
                case 2105:
                    break;
                case 2111:
                    break;
                case 2112:
                    break;
                case 2114:
                    break;
                case 2115:
                    break;
                case 2116:
                    break;
                case 2117:
                    break;
                case 2118:
                    break;
                case 2119:
                    break;
                case 2120:
                    break;
                case 2122:
                    break;
                case 2123:
                    break;
                case 2124:
                    break;
                case 2125:
                    break;
                case 2127:
                    break;
                case 2128:
                    break;
                case 2129:
                    break;
                case 2130:
                    break;
                case 2133:
                    break;
                case 2135:
                    break;
                case 2136:
                    break;
                case 2142:
                    break;
                case 2145:
                    break;
                case 2147:
                    break;
                case 2148:
                    break;
                case 2149:
                    break;
                case 2150:
                    break;
                case 2152:
                    break;
                case 2153:
                    break;
                case 2154:
                    break;
                case 2155:
                    break;
                case 2156:
                    break;
                case 2159:
                    break;
                case 2162:
                    break;
                case 2163:
                    break;
                case 2164:
                    break;
                case 2165:
                    break;
                case 2166:
                    break;
                case 2167:
                    break;
                case 2177:
                    break;
                case 2182:
                    break;
                case 2183:
                    break;
                case 2185:
                    break;
                case 2187:
                    break;
                case 2198:
                    break;
                case 2206:
                    break;
                case 2208:
                    break;
                case 2210:
                    break;
                case 2221:
                    break;
                case 2222:
                    break;
                case 2223:
                    break;
                case 2243:
                    break;
                case 2244:
                    break;
                case 2247:
                    break;
                case 2249:
                    break;
                case 2252:
                    break;
                case 2266:
                    break;
                case 2267:
                    break;
                case 2269:
                    break;
                case 2270:
                    break;
                case 2271:
                    break;
                case 2272:
                    break;
                case 2273:
                    break;
                case 2274:
                    break;
                case 2277:
                    break;
                case 2278:
                    break;
                case 2279:
                    break;
                case 2281:
                    break;
                case 2282:
                    break;
                case 2283:
                    break;
                case 2285:
                    break;
                case 2286:
                    break;
                case 2288:
                    break;
                case 2290:
                    break;
                case 2307:
                    break;
                case 2310:
                    break;
                case 2314:
                    break;
                case 2316:
                    break;
                case 2317:
                    break;
                case 2331:
                    break;
                case 2332:
                    break;
                case 2339:
                    break;
                case 2340:
                    break;
                case 2341:
                    break;
                case 2342:
                    break;
                case 2344:
                    break;
                case 2345:
                    break;
                case 2346:
                    break;
                case 2347:
                    break;
                case 2363:
                    break;
                case 2371:
                    break;
                case 2373:
                    break;
                case 2374:
                    break;
                case 2394:
                    break;
                case 2396:
                    break;
                case 2397:
                    break;
                case 2398:
                    break;
                case 2402:
                    break;
                case 2403:
                    break;
                case 2407:
                    break;
                case 2412:
                    break;
                case 2414:
                    break;
                case 2415:
                    break;
                case 2421:
                    break;
                case 2422:
                    break;
                case 2423:
                    break;
                case 2429:
                    break;
                case 2431:
                    break;
                case 2438:
                    break;
                case 2439:
                    break;
                case 2440:
                    break;
                case 2441:
                    break;
                case 2442:
                    break;
                case 2445:
                    break;
                case 2452:
                    break;
                case 2454:
                    break;
                case 2455:
                    break;
                case 2456:
                    break;
                case 2457:
                    break;
                case 2458:
                    break;
                case 2459:
                    break;
                case 2462:
                    break;
                case 2463:
                    break;
                case 2464:
                    break;
                case 2465:
                    break;
                case 2466:
                    break;
                case 2467:
                    break;
                case 2468:
                    break;
                case 2469:
                    break;
                case 2470:
                    break;
                case 2471:
                    break;
                case 2472:
                    break;
                case 2473:
                    break;
                case 2474:
                    break;
                case 2475:
                    break;
                case 2476:
                    break;
                case 2477:
                    break;
                case 2483:
                    break;
                case 2485:
                    break;
                case 2487:
                    break;
                case 2489:
                    break;
                case 2491:
                    break;
                case 2494:
                    break;
                case 2497:
                    break;
                case 2498:
                    break;
                case 2500:
                    break;
                case 2503:
                    break;
                case 2508:
                    break;
                case 2526:
                    break;
                case 2545:
                    break;
                case 2549:
                    break;
                case 2550:
                    break;
                case 2551:
                    break;
                case 2552:
                    break;
                case 2555:
                    break;
                case 2556:
                    break;
                case 2557:
                    break;
                case 2562:
                    break;
                case 2563:
                    break;
                case 2564:
                    break;
                case 2567:
                    break;
                case 2569:
                    break;
                case 2576:
                    break;
                case 2611:
                    break;
                case 2621:
                    break;
                case 2625:
                    break;
                case 2627:
                    break;
                case 2629:
                    break;
                case 2638:
                    break;
                case 2639:
                    break;
                case 2640:
                    break;
                case 2641:
                    break;
                case 2642:
                    break;
                case 2644:
                    break;
                case 2645:
                    break;
                case 2646:
                    break;
                case 2647:
                    break;
                case 2648:
                    break;
                case 2649:
                    break;
                case 2650:
                    break;
                case 2651:
                    break;
                case 2652:
                    break;
                case 2655:
                    break;
                case 2656:
                    break;
                case 2657:
                    break;
                case 2659:
                    break;
                case 2661:
                    break;
                case 2662:
                    break;
                case 2663:
                    break;
                case 2671:
                    break;
                case 2672:
                    break;
                case 2675:
                    break;
                case 2676:
                    break;
                case 2678:
                    break;
                case 2679:
                    break;
                case 2680:
                    break;
                case 2681:
                    break;
                case 2682:
                    break;
                case 2683:
                    break;
                case 2686:
                    break;
                case 2688:
                    break;
                case 2690:
                    break;
                case 2691:
                    break;
                case 2694:
                    break;
                case 2700:
                    break;
                case 2706:
                    break;
                case 2718:
                    break;
                case 2724:
                    break;
                case 2725:
                    break;
                case 2731:
                    break;
                case 2733:
                    break;
                case 2735:
                    break;
                case 2737:
                    break;
                case 2739:
                    break;
                case 2744:
                    break;
                case 2751:
                    break;
                case 2767:
                    break;
                case 2780:
                    break;
                case 2803:
                    break;
                case 2828:
                    break;
                case 2843:
                    break;
                case 2855:
                    break;
                case 2867:
                    break;
                case 2877:
                    break;
            }
            switch (c10) {
            }
            HashMap hashMap2 = new HashMap(8);
            hashMap2.put(0, 1000000L);
            n0 n0Var22 = g.f35082n;
            hashMap2.put(2, (Long) n0Var22.get(iArr[0]));
            hashMap2.put(3, (Long) g.f35083o.get(iArr[1]));
            hashMap2.put(4, (Long) g.f35084p.get(iArr[2]));
            hashMap2.put(5, (Long) g.f35085q.get(iArr[3]));
            hashMap2.put(10, (Long) g.f35086r.get(iArr[4]));
            hashMap2.put(9, (Long) g.f35087s.get(iArr[5]));
            hashMap2.put(7, (Long) n0Var22.get(iArr[0]));
            this.f35102b = hashMap2;
            this.f35103c = 2000;
            this.f35104d = d2.b.f11299a;
            this.f35105e = true;
        }
    }

    public g(Context context, HashMap hashMap, int i10, s sVar, boolean z10) {
        int i11;
        this.f35089a = u.d(hashMap);
        this.f35091c = new i(i10);
        this.f35092d = sVar;
        this.f35093e = z10;
        if (context != null) {
            o b9 = o.b(context);
            synchronized (b9.f11333c) {
                i11 = b9.f11334d;
            }
            this.f35096i = i11;
            this.f35099l = i(i11);
            o.a aVar = new o.a() { // from class: x2.f
                @Override // d2.o.a
                public final void a(int i12) {
                    int i13;
                    g gVar = g.this;
                    synchronized (gVar) {
                        int i14 = gVar.f35096i;
                        if (i14 == 0 || gVar.f35093e) {
                            if (i14 != i12) {
                                gVar.f35096i = i12;
                                if (i12 != 1 && i12 != 0 && i12 != 8) {
                                    gVar.f35099l = gVar.i(i12);
                                    long d5 = gVar.f35092d.d();
                                    if (gVar.f35094f > 0) {
                                        i13 = (int) (d5 - gVar.f35095g);
                                    } else {
                                        i13 = 0;
                                    }
                                    gVar.j(gVar.h, i13, gVar.f35099l);
                                    gVar.f35095g = d5;
                                    gVar.h = 0L;
                                    gVar.f35098k = 0L;
                                    gVar.f35097j = 0L;
                                    i iVar = gVar.f35091c;
                                    iVar.f35108b.clear();
                                    iVar.f35110d = -1;
                                    iVar.f35111e = 0;
                                    iVar.f35112f = 0;
                                }
                            }
                        }
                    }
                }
            };
            CopyOnWriteArrayList<WeakReference<o.a>> copyOnWriteArrayList = b9.f11332b;
            Iterator<WeakReference<o.a>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference<o.a> next = it.next();
                if (next.get() == null) {
                    copyOnWriteArrayList.remove(next);
                }
            }
            copyOnWriteArrayList.add(new WeakReference<>(aVar));
            b9.f11331a.post(new s1.a(1, b9, aVar));
            return;
        }
        this.f35096i = 0;
        this.f35099l = i(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018 A[Catch: all -> 0x007a, TRY_ENTER, TryCatch #0 {, blocks: (B:27:0x0005, B:9:0x0018, B:12:0x001d, B:14:0x003a, B:16:0x0053, B:18:0x0065, B:19:0x005c, B:20:0x0073), top: B:26:0x0005 }] */
    @Override // e2.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void b(e2.d dVar, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13 = false;
        if (z10) {
            if ((dVar.f12419i & 8) == 8) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                z12 = true;
                if (z12) {
                    return;
                }
                if (this.f35094f > 0) {
                    z13 = true;
                }
                ac.g.i(z13);
                long d5 = this.f35092d.d();
                int i10 = (int) (d5 - this.f35095g);
                this.f35097j += i10;
                long j10 = this.f35098k;
                long j11 = this.h;
                this.f35098k = j10 + j11;
                if (i10 > 0) {
                    this.f35091c.a((int) Math.sqrt(j11), (((float) j11) * 8000.0f) / i10);
                    if (this.f35097j >= 2000 || this.f35098k >= 524288) {
                        this.f35099l = this.f35091c.b();
                    }
                    j(this.h, i10, this.f35099l);
                    this.f35095g = d5;
                    this.h = 0L;
                }
                this.f35094f--;
                return;
            }
        }
        z12 = false;
        if (z12) {
        }
    }

    @Override // e2.i
    public final synchronized void c(e2.d dVar, boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (z10) {
            if ((dVar.f12419i & 8) == 8) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                z12 = true;
            }
        }
        if (!z12) {
            return;
        }
        if (this.f35094f == 0) {
            this.f35095g = this.f35092d.d();
        }
        this.f35094f++;
    }

    @Override // x2.d
    public final void d(Handler handler, i2.a aVar) {
        aVar.getClass();
        d.a.C0507a c0507a = this.f35090b;
        c0507a.getClass();
        c0507a.a(aVar);
        c0507a.f35071a.add(new d.a.C0507a.C0508a(handler, aVar));
    }

    @Override // e2.i
    public final synchronized void e(e2.d dVar, boolean z10, int i10) {
        boolean z11;
        boolean z12 = false;
        if (z10) {
            if ((dVar.f12419i & 8) == 8) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                z12 = true;
            }
        }
        if (!z12) {
            return;
        }
        this.h += i10;
    }

    @Override // x2.d
    public final synchronized long g() {
        return this.f35099l;
    }

    @Override // x2.d
    public final void h(i2.a aVar) {
        this.f35090b.a(aVar);
    }

    public final long i(int i10) {
        Integer valueOf = Integer.valueOf(i10);
        u<Integer, Long> uVar = this.f35089a;
        Long l10 = uVar.get(valueOf);
        if (l10 == null) {
            l10 = uVar.get(0);
        }
        if (l10 == null) {
            l10 = 1000000L;
        }
        return l10.longValue();
    }

    public final void j(final long j10, final int i10, final long j11) {
        if (i10 == 0 && j10 == 0 && j11 == this.f35100m) {
            return;
        }
        this.f35100m = j11;
        Iterator<d.a.C0507a.C0508a> it = this.f35090b.f35071a.iterator();
        while (it.hasNext()) {
            final d.a.C0507a.C0508a next = it.next();
            if (!next.f35074c) {
                next.f35072a.post(new Runnable() { // from class: x2.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i11 = i10;
                        d.a.C0507a.C0508a.this.f35073b.g0(j10, i11, j11);
                    }
                });
            }
        }
    }

    @Override // e2.i
    public final void a() {
    }

    @Override // x2.d
    public final g f() {
        return this;
    }
}
