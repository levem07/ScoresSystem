// 通用登录验证脚本
$(function() {
    // 检查是否已在登录页面，避免无限跳转
    var currentUrl = window.location.href;
    if (currentUrl.indexOf('login.html') > -1) {
        return; // 如果当前是登录页，则不执行验证
    }

    // 发送请求检查登录状态
    $.getJSON("/user/getnowuser")
        .done(function(result) {
            // 检查返回的状态码
            if (result.code !== "0") {
                // 未登录，跳转到登录页
                window.location.href = "/login.html";
            } else {
                // 已登录，更新用户名显示（如果页面有此元素）
                if ($("#nowusername").length) {
                    $("#nowusername").text(result.data);
                }
            }
        })
        .fail(function() {
            // 请求失败（如网络错误、会话过期等），视为未登录
            window.location.href = "/login.html";
        });
});
