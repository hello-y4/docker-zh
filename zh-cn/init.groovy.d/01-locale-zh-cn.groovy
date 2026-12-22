import hudson.plugins.locale.PluginImpl

def locale = PluginImpl.get()
locale.setSystemLocale('zh_CN')
locale.setIgnoreAcceptLanguage(true)
locale.setAllowUserPreferences(false)
locale.save()
