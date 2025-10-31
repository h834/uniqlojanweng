package jp.cafis.sppay.sdk.connector;

import a0.f;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.facebook.stetho.common.Utf8Charset;
import com.facebook.stetho.server.http.HttpHeaders;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Field;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import jp.cafis.sppay.sdk.common.CSPContextManager;
import jp.cafis.sppay.sdk.common.CSPDateFormatter;
import jp.cafis.sppay.sdk.connector.transfer.bankpay.CSPAccountBankPayWebViewActivity;
import jp.cafis.sppay.sdk.connector.transfer.certification.CSPThreeDSecureWebViewActivity;
import jp.cafis.sppay.sdk.connector.transfer.instant.CSPAccountInstantWebViewActivity;
import jp.cafis.sppay.sdk.constants.CSPConstants;
import jp.cafis.sppay.sdk.data.CSPRepository;
import jp.cafis.sppay.sdk.dto.CSPDto;
import jp.cafis.sppay.sdk.dto.CSPDtoUtilities;
import jp.cafis.sppay.sdk.dto.CSPResultDtoBase;
import jp.cafis.sppay.sdk.dto.account.CSPAccountDto;
import jp.cafis.sppay.sdk.dto.account.CSPAccountRegisterResultDto;
import jp.cafis.sppay.sdk.dto.certification.CSPThreeDSecureResultDto;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class CSPConnectorRestBase extends CSPConnectorBase {
    protected String uriIdSuffix = null;

    /* loaded from: classes2.dex */
    public class ConnectionTask implements Callable<CSPDto> {
        private String jsonText;
        private String method;
        private CSPResultDtoBase resultDto;
        private URL url;

        private ConnectionTask() {
            this.url = null;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(14:5|6|7|(10:12|13|14|15|16|17|18|(1:20)|22|23)|31|13|14|15|16|17|18|(0)|22|23) */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0110, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0111, code lost:
        
            jp.cafis.sppay.sdk.dto.CSPDtoUtilities.setErrorResponseInvalidParameter(r7.resultDto, r0.getMessage());
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0108, code lost:
        
            jp.cafis.sppay.sdk.dto.CSPDtoUtilities.setErrorResponseInvalidParameter(r7.resultDto, "-");
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00db, code lost:
        
            r0 = r5.getErrorStream();
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0102 A[Catch: Exception -> 0x0108, IllegalArgumentException -> 0x0110, TRY_LEAVE, TryCatch #9 {IllegalArgumentException -> 0x0110, Exception -> 0x0108, blocks: (B:18:0x00e8, B:20:0x0102), top: B:17:0x00e8 }] */
        @Override // java.util.concurrent.Callable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public CSPDto call() {
            HttpsURLConnection httpsURLConnection;
            HttpsURLConnection httpsURLConnection2 = null;
            try {
                try {
                    httpsURLConnection = (HttpsURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(this.url.openConnection()));
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
            } catch (Exception e10) {
                e = e10;
            }
            try {
                httpsURLConnection.setConnectTimeout(CSPRepository.getInstance().getConnectTimeout());
                httpsURLConnection.setReadTimeout(CSPRepository.getInstance().getReadTimeout());
                httpsURLConnection.setRequestMethod(this.method);
                httpsURLConnection.setRequestProperty("Authorization", "Bearer " + CSPRepository.getInstance().readAccessToken());
                httpsURLConnection.setRequestProperty("X-SdkRequestDate", CSPDateFormatter.getNowDate());
                httpsURLConnection.setRequestProperty("X-SdkVersion", CSPConstants.SDK_VERSION);
                httpsURLConnection.setRequestProperty("X-ApplicationId", CSPRepository.getInstance().readApplicationId());
                httpsURLConnection.setRequestProperty("X-DeviceInfo", Build.MODEL + ";" + Build.VERSION.RELEASE + ";" + Locale.getDefault().toString() + ";" + TimeZone.getDefault().getID());
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setInstanceFollowRedirects(false);
                if (!"GET".equals(this.method) && !"DELETE".equals(this.method)) {
                    httpsURLConnection.addRequestProperty(HttpHeaders.CONTENT_TYPE, "application/json; charset=UTF-8");
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.connect();
                    CSPConnectorRestBase.this.writeOutputStream(this.jsonText, httpsURLConnection.getOutputStream(), Utf8Charset.NAME);
                    InputStream errorStream = httpsURLConnection.getInputStream();
                    String convertInputStreamToString = CSPConnectorRestBase.this.convertInputStreamToString(errorStream, Utf8Charset.NAME);
                    httpsURLConnection.disconnect();
                    CSPConnectorRestBase.this.convertToResponse(new JSONObject(convertInputStreamToString), this.resultDto);
                    if (this.resultDto.getStatusCode().intValue() == 200) {
                        this.resultDto.setResult(true);
                    }
                    return this.resultDto;
                }
                httpsURLConnection.connect();
                InputStream errorStream2 = httpsURLConnection.getInputStream();
                String convertInputStreamToString2 = CSPConnectorRestBase.this.convertInputStreamToString(errorStream2, Utf8Charset.NAME);
                httpsURLConnection.disconnect();
                CSPConnectorRestBase.this.convertToResponse(new JSONObject(convertInputStreamToString2), this.resultDto);
                if (this.resultDto.getStatusCode().intValue() == 200) {
                }
                return this.resultDto;
            } catch (SocketTimeoutException unused3) {
                httpsURLConnection2 = httpsURLConnection;
                CSPDtoUtilities.setErrorNetworkTimeout(this.resultDto);
                CSPResultDtoBase cSPResultDtoBase = this.resultDto;
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
                return cSPResultDtoBase;
            } catch (IOException unused4) {
                httpsURLConnection2 = httpsURLConnection;
                CSPDtoUtilities.setErrorConnectionFailed(this.resultDto);
                CSPResultDtoBase cSPResultDtoBase2 = this.resultDto;
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
                return cSPResultDtoBase2;
            } catch (Exception e11) {
                e = e11;
                httpsURLConnection2 = httpsURLConnection;
                CSPDtoUtilities.setErrorInternalError(this.resultDto, "Android", "CSPConnectorRestBase", e.getClass().getName() + " : " + e.getMessage());
                CSPResultDtoBase cSPResultDtoBase3 = this.resultDto;
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
                return cSPResultDtoBase3;
            } catch (Throwable th3) {
                th = th3;
                httpsURLConnection2 = httpsURLConnection;
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String convertInputStreamToString(InputStream inputStream, String str) {
        StringBuilder sb2 = new StringBuilder();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, str);
        try {
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        sb2.append(readLine);
                    } else {
                        bufferedReader.close();
                        inputStreamReader.close();
                        return sb2.toString();
                    }
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    inputStreamReader.close();
                } catch (Throwable th4) {
                    th2.addSuppressed(th4);
                }
                throw th3;
            }
        }
    }

    private String convertToPathVariableUri(String str, CSPDto cSPDto) {
        StringBuffer stringBuffer = new StringBuffer();
        Matcher matcher = Pattern.compile("\\{(\\w+)\\}").matcher(str);
        while (matcher.find()) {
            Field fieldFromClass = getFieldFromClass(cSPDto.getClass(), matcher.group(1));
            if (fieldFromClass != null) {
                fieldFromClass.setAccessible(true);
                String str2 = (String) fieldFromClass.get(cSPDto);
                if (str2 != null && str2.length() >= 1) {
                    matcher.appendReplacement(stringBuffer, encodeStr(str2));
                } else {
                    throw new IllegalArgumentException();
                }
            } else {
                throw new IllegalArgumentException();
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeOutputStream(String str, OutputStream outputStream, String str2) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, str2);
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
            try {
                bufferedWriter.write(str);
                bufferedWriter.flush();
                bufferedWriter.close();
                outputStreamWriter.close();
            } finally {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    outputStreamWriter.close();
                } catch (Throwable th4) {
                    th2.addSuppressed(th4);
                }
                throw th3;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:10|11|(6:16|17|18|19|20|21)|26|17|18|19|20|21) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0120, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0121, code lost:
    
        jp.cafis.sppay.sdk.dto.CSPDtoUtilities.setErrorInternalError(r14, "Android", "CSPConnectorRestBase", "センタへの接続設定に誤りがあります。" + r12.getClass().getName() + " : " + r12.getMessage());
     */
    @Override // jp.cafis.sppay.sdk.connector.CSPConnector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean exchange(String str, CSPDto cSPDto, CSPResultDtoBase cSPResultDtoBase) {
        Context context = CSPContextManager.getInstance().getContext();
        if (context == null) {
            CSPDtoUtilities.setErrorSdkUnInitialized(cSPResultDtoBase);
            return cSPResultDtoBase.getResult();
        }
        String str2 = context.getString(context.getResources().getIdentifier("csp_uri" + this.uriIdSuffix, "string", context.getPackageName())) + "/" + context.getString(context.getResources().getIdentifier("csp_api_version", "string", context.getPackageName())) + "/" + context.getString(context.getResources().getIdentifier(f.i("csp_", str, "_api"), "string", context.getPackageName()));
        String string = context.getResources().getString(context.getResources().getIdentifier(f.i("csp_", str, "_method"), "string", context.getPackageName()));
        String string2 = context.getResources().getString(context.getResources().getIdentifier(f.i("csp_", str, "_parameter"), "string", context.getPackageName()));
        List<String> arrayList = new ArrayList<>();
        if (!"".equals(string2)) {
            arrayList = Arrays.asList(string2.split(","));
        }
        ConnectionTask connectionTask = new ConnectionTask();
        connectionTask.method = string;
        connectionTask.resultDto = cSPResultDtoBase;
        try {
            String convertToPathVariableUri = convertToPathVariableUri(str2, cSPDto);
            if (!"GET".equals(string) && !"DELETE".equals(string)) {
                connectionTask.jsonText = convertToJson(cSPDto, arrayList);
                connectionTask.url = new URL(convertToPathVariableUri);
                ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
                newCachedThreadPool.submit(connectionTask).get();
                newCachedThreadPool.shutdown();
                return cSPResultDtoBase.getResult();
            }
            convertToPathVariableUri = convertToPathVariableUri + convertToQueryParam(cSPDto, arrayList);
            connectionTask.url = new URL(convertToPathVariableUri);
            ExecutorService newCachedThreadPool2 = Executors.newCachedThreadPool();
            newCachedThreadPool2.submit(connectionTask).get();
            newCachedThreadPool2.shutdown();
            return cSPResultDtoBase.getResult();
        } catch (Exception e10) {
            CSPDtoUtilities.setErrorInternalError(cSPResultDtoBase, "Android", "CSPConnectorRestBase", "リクエストの変換に失敗しました。" + e10.getClass().getName() + " : " + e10.getMessage());
            return cSPResultDtoBase.getResult();
        }
    }

    @Override // jp.cafis.sppay.sdk.connector.CSPConnectorBase
    public Intent prepareAccountBankPayIntent(CSPAccountDto cSPAccountDto, CSPAccountRegisterResultDto cSPAccountRegisterResultDto) {
        Intent intent = new Intent(CSPContextManager.getInstance().getContext(), (Class<?>) CSPAccountBankPayWebViewActivity.class);
        intent.putExtra("financeURL", cSPAccountRegisterResultDto.getFinanceURL());
        intent.putExtra("method", cSPAccountRegisterResultDto.getMethod());
        intent.putExtra("passingData", cSPAccountRegisterResultDto.getPassingData());
        return intent;
    }

    @Override // jp.cafis.sppay.sdk.connector.CSPConnectorBase
    public Intent prepareAccountInstantIntent(CSPAccountDto cSPAccountDto, CSPAccountRegisterResultDto cSPAccountRegisterResultDto) {
        Intent intent = new Intent(CSPContextManager.getInstance().getContext(), (Class<?>) CSPAccountInstantWebViewActivity.class);
        intent.putExtra("financeURL", cSPAccountRegisterResultDto.getFinanceURL());
        intent.putExtra("method", cSPAccountRegisterResultDto.getMethod());
        intent.putExtra("passingData", cSPAccountRegisterResultDto.getPassingData());
        return intent;
    }

    @Override // jp.cafis.sppay.sdk.connector.CSPConnectorBase
    public Intent prepareThreeDSecureIntent(CSPThreeDSecureResultDto cSPThreeDSecureResultDto) {
        Intent intent = new Intent(CSPContextManager.getInstance().getContext(), (Class<?>) CSPThreeDSecureWebViewActivity.class);
        intent.putExtra("mpiHostingInfoString", cSPThreeDSecureResultDto.getMpiHostingInfo().toString());
        intent.putExtra("bgConnectUrl", cSPThreeDSecureResultDto.getBgConnectUrl());
        return intent;
    }

    public abstract void setUriIdSuffix();
}
